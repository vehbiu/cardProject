package me.vehbi.trade.Person;

import me.vehbi.trade.Card.Card;

import java.util.ArrayList;

public class Person {
    private final String name;
    private ExpLevel expLevel;
    private ArrayList<Card> ownedCards;

    public Person(String name, ExpLevel expLevel, ArrayList<Card> ownedCads) {
        this.name = name;
        this.expLevel = expLevel;
        this.ownedCards = ownedCads;
    }
}
