package me.vehbi.trade.Card;

public class Card {
    private final String name;
    private final int id;
    private final double price;
    private Rarity rarity;


    public Card(String name, int id, double price, Rarity rarity) {
        this.name = name;
        this.id = id;
        this.price = price;
        this.rarity = rarity;
    }

    @Override
    public String toString() {
        return String.format("%s, %s, %s", this.name, this.rarity.getEnglishRarity(), this.price);
    }

    public String getName() {
        return this.name;
    }
}
