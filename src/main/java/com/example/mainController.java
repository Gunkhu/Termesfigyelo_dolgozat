package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class mainController {

    @FXML
    void onClickGoAboutButton(ActionEvent event) {
        App.setRoot("aboutScene");
    }

    @FXML
    void onClickGoContentButton(ActionEvent event) {
        App.setRoot("contentScene");
    }

}
