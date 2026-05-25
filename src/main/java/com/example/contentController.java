/*
* File: contentController.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft I/N
* Date: 2026-05-25
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
package com.example;

import java.time.LocalDate;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class contentController {

    @FXML
    private TableColumn<Termes, Integer> harvestColumn;

    @FXML
    private TableView<Termes> harvestTable;

    @FXML
    private TableColumn<Termes, LocalDate> harvestendColumn;

    @FXML
    private TableColumn<Termes, Integer> idColumn;

    @FXML
    private TableColumn<Termes, String> nameColumn;

    @FXML
    private TableColumn<Termes, String> vineyardColumn;

    @FXML
    void onClickGoBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }


    @FXML
    void initialize(){
        List<Termes> termesList = Storage.readContent();

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        vineyardColumn.setCellValueFactory(new PropertyValueFactory<>("vineyard"));
        harvestColumn.setCellValueFactory(new PropertyValueFactory<>("harvest"));
        harvestendColumn.setCellValueFactory(new PropertyValueFactory<>("harvestEnd"));

        harvestTable.getItems().addAll(termesList);
        
    }
}
