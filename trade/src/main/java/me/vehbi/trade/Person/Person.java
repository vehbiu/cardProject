package me.vehbi.trade.Person;
import me.vehbi.trade.Card.Card;

import java.util.ArrayList;


public class Person {
    private final String name;
    private ExpLevel expLevel;
    private ArrayList<Card> ownedCards;

//    public Person(String name, ExpLevel expLevel, ArrayList<OwnedCard> ownedCards) {
    public Person(String name, ExpLevel expLevel, ArrayList<Card> ownedCards) {
        this.name = name;
        this.expLevel = expLevel;
        this.ownedCards = new ArrayList<Card>();

//        this.ownedCards = (ownedCards == null) ? new ArrayList<OwnedCard>() : ownedCards;
    }

//    public ArrayList<OwnedCard> getOwnedCards() {
//        if (ownedCards == null) return new ArrayList<OwnedCard>();
    public ArrayList<Card> getOwnedCards() {
        return ownedCards;
    }

    public void setOwnedCards(ArrayList<Card> ownedCards) {
        this.ownedCards = ownedCards;
    }

    public void addOwnedCard(Card ownedCard) {
        this.ownedCards.add(ownedCard);
    }

    public ExpLevel getExpLevel() {
        return expLevel;
    }

    public void setExpLevel(ExpLevel expLevel) {
        this.expLevel = expLevel;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return String.format("%s, lvl: %s, %s owned", this.name, this.expLevel, this.getOwnedCards().size());
    }

}
