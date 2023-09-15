package me.vehbi.trade;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TabPane;
import javafx.scene.input.MouseEvent;
import me.vehbi.trade.Person.ExpLevel;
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


    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void initialize() {
        System.out.println("Inti");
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
//            if (tab.getText() == this.selectedPerson.getName()) {
//                tab.setDisable(true);
//            }
        });
    }

    @FXML
    public void changePerson() {
        this.selectedPerson = (Person) this.peopleList.getSelectionModel().getSelectedItem();
        this.updateSelectedUserData();
        System.out.println(this.selectedPerson);

    }
}