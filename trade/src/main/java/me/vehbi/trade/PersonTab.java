package me.vehbi.trade;

import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import me.vehbi.trade.Person.Person;

public class PersonTab extends Tab {
    public PersonTab(Person person) {
        Label label = new Label(person.getName());
        this.setText(person.getName().repeat(15));
        this.setContent(label);
    }
}
