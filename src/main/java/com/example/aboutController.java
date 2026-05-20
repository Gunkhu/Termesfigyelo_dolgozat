/*
* File: aboutController.java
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

public class aboutController {

    @FXML
    void onClickGoBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

}
