module me.vehbi.trade {
    requires javafx.controls;
    requires javafx.fxml;


    opens me.vehbi.trade to javafx.fxml;
    exports me.vehbi.trade;
}