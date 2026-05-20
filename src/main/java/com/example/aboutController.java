package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class aboutController {

    @FXML
    void onClickGoBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

}
