module no.gg.meal_manager {
    requires javafx.controls;
    requires javafx.fxml;

    opens no.gg.meal_manager to javafx.fxml;
    exports no.gg.meal_manager;
}
