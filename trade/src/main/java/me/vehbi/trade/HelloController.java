package me.vehbi.trade;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TabPane;
import javafx.scene.input.MouseEvent;
import me.vehbi.trade.Card.Card;
import me.vehbi.trade.Card.Rarity;
import me.vehbi.trade.Person.ExpLevel;
//import me.vehbi.trade.Person.OwnedCard;
import me.vehbi.trade.Person.Person;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController {
    public ListView peopleList;
    @FXML
    private Label welcomeText;
    @FXML
    private TabPane tabPane;
    private Person selectedPerson;
    private final Person[] people = new Person[]{
            new Person("Vehbi", ExpLevel.HIGH, null),
            new Person("John", ExpLevel.MEDIUM, null),
            new Person("Adam", ExpLevel.LOW, null),
            new Person("Joe", ExpLevel.LOW, null),
            new Person("Jane", ExpLevel.MEDIUM, null),
            new Person("Billy", ExpLevel.HIGH, null),
            new Person("Sally", ExpLevel.LOW, null),
            new Person("Bob", ExpLevel.MEDIUM, null),
    };
    private final Card[] cards = new Card[]{
            new Card("Charizard", 1, 100.0, Rarity.HIGH),
            new Card("Pikachu", 2, 50.0, Rarity.MEDIUM),
            new Card("Bulbasaur", 3, 20.0, Rarity.LOW),
            new Card("Squirtle", 4, 20.0, Rarity.LOW),
            new Card("Eevee", 5, 20.0, Rarity.LOW),
            new Card("Mewtwo", 6, 100.0, Rarity.HIGH),
            new Card("Rayquaza", 7, 100.0, Rarity.HIGH),
            new Card("Groudon", 8, 100.0, Rarity.HIGH),
            new Card("Kyogre", 9, 100.0, Rarity.HIGH),
            new Card("Arceus", 10, 100.0, Rarity.HIGH),
            new Card("Lucario", 11, 50.0, Rarity.MEDIUM),
            new Card("Gengar", 12, 50.0, Rarity.MEDIUM),
            new Card("Sylveon", 13, 20.0, Rarity.LOW),
            new Card("Espeon", 14, 20.0, Rarity.LOW),
            new Card("Umbreon", 15, 20.0, Rarity.LOW)
    };


    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void initialize() {
        System.out.println("Inti");
        // give all cards to all people randomly
        for (Card card : cards) {
            Person person = this.people[(int) (Math.random() * this.people.length)];
            person.addOwnedCard(card);
            System.out.printf("Added %s to %s\n", card.getName(), person);
        }
        this.peopleList.getItems().addAll(this.people);
        for (Person person : this.people) {
            this.tabPane.getTabs().add(new PersonTab(person));
//            this.peopleList.getItems().add(person);
            System.out.println("Added");
        }
    }

    private void updateSelectedUserData() {
        this.tabPane.getTabs().forEach(tab -> {
            tab.setDisable(tab.getText().equals(this.selectedPerson.getName()));
        });
    }

    @FXML
    public void changePerson() {
        this.selectedPerson = (Person) this.peopleList.getSelectionModel().getSelectedItem();
        this.updateSelectedUserData();
        System.out.println(this.selectedPerson);

    }
}