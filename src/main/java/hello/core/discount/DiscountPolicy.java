package hello.core.discount;

import hello.core.member.Member;

public interface DiscountPolicy {

    /**
     *
     * @param member
     * @param price
     * @return discount amount e.g -> Something costs 1000, returns 100 if discount was 100
     */

    int discount(Member member, int price);
}
