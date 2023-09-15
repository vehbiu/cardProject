package me.vehbi.trade.Person;
import me.vehbi.trade.Card.Card;
import java.util.ArrayList;


public class Person {
    private final String name;
    private ExpLevel expLevel;
    private ArrayList<OwnedCard> ownedCards;

    public Person(String name, ExpLevel expLevel, ArrayList<OwnedCard> ownedCads) {
        this.name = name;
        this.expLevel = expLevel;
        this.ownedCards = ownedCads;
    }

    public ArrayList<OwnedCard> getOwnedCards() {
        if (ownedCards == null) return new ArrayList<OwnedCard>();
        return ownedCards;
    }

    public void setOwnedCards(ArrayList<OwnedCard> ownedCards) {
        this.ownedCards = ownedCards;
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
