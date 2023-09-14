package me.vehbi.trade;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import me.vehbi.trade.Person.ExpLevel;
import me.vehbi.trade.Person.Person;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    private Label welcomeText;
    @FXML
    private TabPane tabPane;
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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Inti");
        for (Person person : this.people) {
            this.tabPane.getTabs().add(new PersonTab(person));
            System.out.println("Added");
        }
    }}