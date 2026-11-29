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

public class UpdateEventController {

    @FXML private ComboBox<String> selectEventCB;
    @FXML private TextField eventNameTF;
    @FXML private DatePicker eventDateDP;
    @FXML private TextField eventTimeTF;
    @FXML private TextArea descriptionTA;
    @FXML private TextField filterTF;
    @FXML private TableView<Event> tableView;
    @FXML private TableColumn idTC;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn dateTC;
    @FXML private TableColumn timeTC;
    @FXML private TableColumn descTC;

    ObservableList<Event> list = FXCollections.observableArrayList();
    FilteredList<Event> filtered;

    @FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("eventId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("eventName"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeTC.setCellValueFactory(new PropertyValueFactory<>("time"));
        descTC.setCellValueFactory(new PropertyValueFactory<>("description"));

        List temp = BinaryFileUtil.load("events.bin");
        if(temp != null) list.addAll(temp);

        for(Event e : list){
            selectEventCB.getItems().add(e.getEventId());
        }

        filtered = new FilteredList<>(list, p -> true);
        tableView.setItems(filtered);

        selectEventCB.setOnAction(ev -> {
            String id = selectEventCB.getValue();
            if(id != null){
                for(Event e : list){
                    if(e.getEventId().equals(id)){
                        eventNameTF.setText(e.getEventName());
                        eventDateDP.setValue(e.getDate());
                        eventTimeTF.setText(e.getTime());
                        descriptionTA.setText(e.getDescription());
                        break;
                    }
                }
            }
        });

        filterTF.textProperty().addListener((o, oldV, newV) -> {
            filtered.setPredicate(e -> {
                if(newV == null || newV.isEmpty()) return true;
                String s = newV.toLowerCase();
                return e.getEventId().toLowerCase().contains(s) || e.getEventName().toLowerCase().contains(s);
            });
        });
    }

    public void showAlert(String msg){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }

    @FXML
    public void updateButtonOA() {
        String id = selectEventCB.getValue();
        if(id == null){
            showAlert("select event");
            return;
        }

        String name = eventNameTF.getText().trim();
        LocalDate date = eventDateDP.getValue();
        String time = eventTimeTF.getText().trim();
        String desc = descriptionTA.getText().trim();

        if(name.isEmpty()){
            showAlert("name cannot empty");
            return;
        }
        if(date == null){
            showAlert("select date");
            return;
        }
        if(time.isEmpty()){
            showAlert("enter time");
            return;
        }
        if(desc.isEmpty()){
            showAlert("enter description");
            return;
        }

        for(Event e : list){
            if(e.getEventId().equals(id)){
                e.setEventName(name);
                e.setDate(date);
                e.setTime(time);
                e.setDescription(desc);
                break;
            }
        }

        BinaryFileUtil.save("events.bin", list);
        tableView.refresh();

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setContentText("updated");
        ok.showAndWait();

        selectEventCB.getSelectionModel().clearSelection();
        eventNameTF.clear();
        eventDateDP.setValue(null);
        eventTimeTF.clear();
        descriptionTA.clear();
    }

    @FXML
    public void clearButtonOA() {
        selectEventCB.getSelectionModel().clearSelection();
        eventNameTF.clear();
        eventDateDP.setValue(null);
        eventTimeTF.clear();
        descriptionTA.clear();
    }
}
