package me.vehbi.cardprojectbutbad;

public class Person {
    private final String name;
    private Card ownedCard1;
    private Card ownedCard2;
    private Card ownedCard3;
    private Card ownedCard4;
    private Card ownedCard5;
    private Card ownedCard6;
    private double money;


    public void addOwnedCards(Card... cards) {
        for (Card card : cards) {
            if (this.ownedCard1 == null) {
                this.ownedCard1 = card;
            } else if (this.ownedCard2 == null) {
                this.ownedCard2 = card;
            } else if (this.ownedCard3 == null) {
                this.ownedCard3 = card;
            } else if (this.ownedCard4 == null) {
                this.ownedCard4 = card;
            } else if (this.ownedCard5 == null) {
                this.ownedCard5 = card;
            } else if (this.ownedCard6 == null) {
                this.ownedCard6 = card;
            } else {
                throw new RuntimeException("Person already has 6 cards");
            }
        }
    }

    public Card getOwnedCard1() {
        return ownedCard1;
    }
    public Card getOwnedCard2() {
        return ownedCard2;
    }

    public void setOwnedCard1(Card card) {
        this.ownedCard1 = card;
    }
    public void setOwnedCard2(Card card) {
        this.ownedCard2 = card;
    }
    public Person(String name, double money) {
        this.name = name;
        this.money = money;
    }

    public Person(String name) {
        this.name = name;
        this.money = 0D;
    }

    public double getMoney() {
        return money;
    }

    public String getName() {
        return name;
    }

    public Card getOwnedCard3() {
        return ownedCard3;
    }

    public void setOwnedCard3(Card ownedCard3) {
        this.ownedCard3 = ownedCard3;
    }

    public Card getOwnedCard4() {
        return ownedCard4;
    }

    public void setOwnedCard4(Card ownedCard4) {
        this.ownedCard4 = ownedCard4;
    }

    public Card getOwnedCard5() {
        return ownedCard5;
    }

    public void setOwnedCard5(Card ownedCard5) {
        this.ownedCard5 = ownedCard5;
    }

    public Card getOwnedCard6() {
        return ownedCard6;
    }

    public void setOwnedCard6(Card ownedCard6) {
        this.ownedCard6 = ownedCard6;
    }
}
