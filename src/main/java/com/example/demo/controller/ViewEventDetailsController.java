package com.example.demo.controller;

import com.example.demo.model.Event;
import com.example.demo.util.BinaryFileUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ViewEventDetailsController {

    @FXML private TextField filterTF;
    @FXML private TableView<Event> tableView;
    @FXML private TableColumn idTC;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn categoryTC;
    @FXML private TableColumn dateTC;
    @FXML private TableColumn timeTC;
    @FXML private TableColumn venueTC;
    @FXML private TextArea detailsTA;

    ObservableList<Event> list = FXCollections.observableArrayList();
    FilteredList<Event> filtered;

    @FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("eventId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("eventName"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeTC.setCellValueFactory(new PropertyValueFactory<>("time"));
        venueTC.setCellValueFactory(new PropertyValueFactory<>("venue"));

        List temp = BinaryFileUtil.load("events.bin");
        if(temp != null) list.addAll(temp);

        filtered = new FilteredList<>(list, p -> true);
        tableView.setItems(filtered);

        filterTF.textProperty().addListener((o, oldV, newV) -> {
            filtered.setPredicate(e -> {
                if(newV == null || newV.isEmpty()) return true;
                String s = newV.toLowerCase();
                return e.getEventId().toLowerCase().contains(s)
                        || e.getEventName().toLowerCase().contains(s)
                        || e.getCategory().toLowerCase().contains(s)
                        || e.getVenue().toLowerCase().contains(s);
            });
        });

        tableView.getSelectionModel().selectedItemProperty().addListener((a,b,c) -> {
            if(c != null){
                detailsTA.setText("ID: " + c.getEventId() + "\nName: " + c.getEventName()
                        + "\nCategory: " + c.getCategory() + "\nDate: " + c.getDate()
                        + "\nTime: " + c.getTime() + "\nVenue: " + c.getVenue()
                        + "\n\nDescription:\n" + c.getDescription());
            }else{
                detailsTA.clear();
            }
        });
    }

    @FXML
    public void clearFilterOA() {
        filterTF.clear();
    }
}
