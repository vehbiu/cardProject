package me.vehbi.trade;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.layout.VBox;
import me.vehbi.trade.Person.OwnedCard;
import me.vehbi.trade.Person.Person;

public class PersonTab extends Tab {
    public PersonTab(Person person) {
//        have text on top saying Name: {name} and level: {level}, have a list of cards owned by the person with a card name and amount
        VBox vBox = new VBox();
        vBox.getChildren().add(new Label("Name: " + person.getName()));
        vBox.getChildren().add(new Label("Level: " + person.getExpLevel()));
        for (OwnedCard ownedCard : person.getOwnedCards()) {
            vBox.getChildren().add(new Label(ownedCard.getCard().getName() + ": " + ownedCard.getAmount()));
        }

//        Label label = new Label(person.getName().repeat(15));
//        VBox vBox = new VBox();
//        vBox.getChildren().add(label);
        this.setText(person.getName());
        this.setContent(vBox);
    }
}
