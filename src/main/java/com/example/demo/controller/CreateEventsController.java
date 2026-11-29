package com.example.demo.controller;

import com.example.demo.model.Event;
import com.example.demo.util.BinaryFileUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

public class CreateEventsController {

    @FXML private TextField eventNameTF;
    @FXML private ComboBox<String> categoryCB;
    @FXML private TextArea descriptionTA;
    @FXML private DatePicker eventDateDP;
    @FXML private TextField eventTimeTF;
    @FXML private ComboBox<String> venueCB;
    @FXML private TextField filterTF;
    @FXML private TableView<Event> tableView;
    @FXML private TableColumn idTC;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn categoryTC;
    @FXML private TableColumn dateTC;
    @FXML private TableColumn timeTC;
    @FXML private TableColumn venueTC;

    ObservableList<Event> list = FXCollections.observableArrayList();
    FilteredList<Event> filtered;
    int nextId = 1;

    @FXML
    public void initialize() {
        categoryCB.getItems().addAll("Conference","Workshop","Seminar","Concert","Sports","Cultural");
        venueCB.getItems().addAll("Auditorium","Room 101","Room 102","Lab","Outdoor","Hall A");

        idTC.setCellValueFactory(new PropertyValueFactory<>("eventId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("eventName"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<>("category"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeTC.setCellValueFactory(new PropertyValueFactory<>("time"));
        venueTC.setCellValueFactory(new PropertyValueFactory<>("venue"));

        List temp = BinaryFileUtil.load("events.bin");
        if(temp != null) list.addAll(temp);

        // get next id
        for(Event e : list){
            try{
                int n = Integer.parseInt(e.getEventId().replace("E",""));
                if(n >= nextId) nextId = n+1;
            }catch(Exception ex){}
        }

        filtered = new FilteredList<>(list, p -> true);
        tableView.setItems(filtered);

        filterTF.textProperty().addListener((o, oldV, newV) -> {
            filtered.setPredicate(e -> {
                if(newV == null || newV.isEmpty()) return true;
                String s = newV.toLowerCase();
                return e.getEventId().toLowerCase().contains(s)
                        || e.getEventName().toLowerCase().contains(s)
                        || e.getCategory().toLowerCase().contains(s);
            });
        });
    }

    public void showAlert(String msg){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }

    @FXML
    public void saveButtonOA() {
        String name = eventNameTF.getText().trim();
        String cat = categoryCB.getValue();
        String desc = descriptionTA.getText().trim();
        LocalDate date = eventDateDP.getValue();
        String time = eventTimeTF.getText().trim();
        String venue = venueCB.getValue();

        if(name.isEmpty()){
            showAlert("enter event name");
            return;
        }
        if(cat == null){
            showAlert("select category");
            return;
        }
        if(desc.isEmpty()){
            showAlert("enter description");
            return;
        }
        if(date == null){
            showAlert("select date");
            return;
        }
        if(date.isBefore(LocalDate.now())){
            showAlert("date cannot be past");
            return;
        }
        if(time.isEmpty()){
            showAlert("enter time");
            return;
        }
        if(venue == null){
            showAlert("select venue");
            return;
        }

        String eid = "E" + String.format("%03d", nextId);
        nextId++;

        Event e = new Event(eid, name, cat, desc, date, time, venue);
        list.add(e);
        BinaryFileUtil.save("events.bin", list);

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setContentText("event created: " + eid);
        ok.showAndWait();

        eventNameTF.clear();
        categoryCB.getSelectionModel().clearSelection();
        descriptionTA.clear();
        eventDateDP.setValue(null);
        eventTimeTF.clear();
        venueCB.getSelectionModel().clearSelection();
    }

    @FXML
    public void deleteButtonOA() {
        Event selected = tableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            showAlert("select event first");
            return;
        }
        list.remove(selected);
        BinaryFileUtil.save("events.bin", list);
    }

    @FXML
    public void clearButtonOA() {
        eventNameTF.clear();
        categoryCB.getSelectionModel().clearSelection();
        descriptionTA.clear();
        eventDateDP.setValue(null);
        eventTimeTF.clear();
        venueCB.getSelectionModel().clearSelection();
    }
}
