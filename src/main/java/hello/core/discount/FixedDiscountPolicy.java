package hello.core.discount;

import hello.core.member.Member;
import hello.core.member.Tier;

public class FixedDiscountPolicy implements DiscountPolicy{

    private int discountFixedAmount = 1000;

    @Override
    public int discount(Member member, int price) {
        if(member.getTier() == Tier.VIP){
            return discountFixedAmount;
        }
        else{
            return 0;
        }
    }
}
