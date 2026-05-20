/*
* File: mainController.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft I/N
* Date: 2026-05-20
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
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
