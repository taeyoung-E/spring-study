package hello.core.beanfind;

import hello.core.discount.DiscountPolicy;
import hello.core.discount.FixedDiscountPolicy;
import hello.core.discount.RateDiscountPolicy;
import org.assertj.core.api.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoUniqueBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

public class ApplicationContextExtendsFindTest {
    ApplicationContext ac = new AnnotationConfigApplicationContext(TestConfig.class);


    @Test
    @DisplayName("Searching by parent type, if there's more than 2 child, there will be an exception" +
           "NoUniqueBeanDefinitionException")
    void findBeanByParentTypeDuplicate(){
        Assertions.assertThrows(NoUniqueBeanDefinitionException.class,
                () -> ac.getBean(DiscountPolicy.class));
    }

    @Test
    @DisplayName("If searching by the parent type, specify the name of the bean")
    void findBeanByParentTypeBeanName(){
        DiscountPolicy rd = ac.getBean("rateDiscountPolicy", DiscountPolicy.class);
        org.assertj.core.api.Assertions.assertThat(rd).isInstanceOf(RateDiscountPolicy.class);
    }

    @Test
    @DisplayName("Searching by the specific child type")
    void findBeanBySubType(){
        RateDiscountPolicy rateDiscountPolicy = ac.getBean(RateDiscountPolicy.class);
        org.assertj.core.api.Assertions.assertThat(rateDiscountPolicy).isInstanceOf(RateDiscountPolicy.class);
    }

    @Test
    @DisplayName("Find all beans by parent type")
    void findAllByParentType(){
        Map<String,DiscountPolicy> allBeans = ac.getBeansOfType(DiscountPolicy.class);
        for(String key : allBeans.keySet()){
            System.out.println("Name = " + key + ", BeanType = " + allBeans.get(key));
        }
        org.assertj.core.api.Assertions.assertThat(allBeans.size()).isEqualTo(2);
    }

    @Test
    @DisplayName("Find all by ObjectType")
    void findAllByObjectType(){
        Map<String, Object> beansOfType = ac.getBeansOfType(Object.class);
        for(String key : beansOfType.keySet()){
            System.out.println("Name = " + key + ", BeanType = " + beansOfType.get(key));
        }
    }

    @Configuration
    static class TestConfig{
        @Bean
        public DiscountPolicy rateDiscountPolicy(){
            return new RateDiscountPolicy();
        }

        @Bean
        public DiscountPolicy fixedDiscountPolicy(){
            return new FixedDiscountPolicy();
        }
    }
}
