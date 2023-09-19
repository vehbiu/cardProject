package me.vehbi.trade;

import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.layout.VBox;
import me.vehbi.trade.Card.Card;
//import me.vehbi.trade.Person.OwnedCard;
import me.vehbi.trade.Person.Person;

public class PersonTab extends Tab {
    public PersonTab(Person person) {
//        have text on top saying Name: {name} and level: {level}, have a list of cards owned by the person with a card name and amount
        VBox vBox = new VBox();
        vBox.getChildren().add(new Label("Name: " + person.getName()));
        vBox.getChildren().add(new Label("Level: " + person.getExpLevel()));
        ListView<Card> listView = new ListView<>();
        for (Card ownedCard : person.getOwnedCards()) {
            System.out.printf("Adding %s to list%n", ownedCard.getName());
            listView.getItems().add(ownedCard);
//            vBox.getChildren().add(new Label(ownedCard.getName()));
        }

//        Label label = new Label(person.getName().repeat(15));
//        VBox vBox = new VBox();
//        vBox.getChildren().add(label);
        this.setText(person.getName());
        vBox.getChildren().add(listView);
        this.setContent(vBox);
    }
}
