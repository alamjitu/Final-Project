package com.example.demo.controller;

import com.example.demo.model.Event;
import com.example.demo.model.EventSchedule;
import com.example.demo.util.BinaryFileUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

public class ManageSchedulesController {

    @FXML private ComboBox<String> selectEventCB;
    @FXML private DatePicker eventDateDP;
    @FXML private TextField eventTimeTF;
    @FXML private TextField filterTF;
    @FXML private TableView<EventSchedule> tableView;
    @FXML private TableColumn idTC;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn dateTC;
    @FXML private TableColumn timeTC;

    ObservableList<EventSchedule> list = FXCollections.observableArrayList();
    FilteredList<EventSchedule> filtered;

    @FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("eventId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("eventName"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeTC.setCellValueFactory(new PropertyValueFactory<>("time"));

        List events = BinaryFileUtil.load("events.bin");
        if(events != null){
            for(Object o : events){
                Event e = (Event) o;
                selectEventCB.getItems().add(e.getEventId() + " - " + e.getEventName());
            }
        }

        List temp = BinaryFileUtil.load("schedules.bin");
        if(temp != null) list.addAll(temp);

        filtered = new FilteredList<>(list, p -> true);
        tableView.setItems(filtered);

        filterTF.textProperty().addListener((o, oldV, newV) -> {
            filtered.setPredicate(s -> {
                if(newV == null || newV.isEmpty()) return true;
                String low = newV.toLowerCase();
                return s.getEventId().toLowerCase().contains(low) || s.getEventName().toLowerCase().contains(low);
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
        String selected = selectEventCB.getValue();
        if(selected == null){
            showAlert("select event");
            return;
        }
        LocalDate date = eventDateDP.getValue();
        if(date == null){
            showAlert("select date");
            return;
        }
        String time = eventTimeTF.getText().trim();
        if(time.isEmpty()){
            showAlert("enter time");
            return;
        }

        String eid = selected.split(" - ")[0];
        String ename = selected.substring(selected.indexOf(" - ")+3);

        boolean found = false;
        for(EventSchedule s : list){
            if(s.getEventId().equals(eid)){
                s.setDate(date);
                s.setTime(time);
                found = true;
                break;
            }
        }
        if(found == false){
            EventSchedule sc = new EventSchedule(eid, ename, date, time);
            list.add(sc);
        }

        BinaryFileUtil.save("schedules.bin", list);
        tableView.refresh();

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setContentText("schedule saved");
        ok.showAndWait();

        selectEventCB.getSelectionModel().clearSelection();
        eventDateDP.setValue(null);
        eventTimeTF.clear();
    }

    @FXML
    public void deleteButtonOA() {
        EventSchedule selected = tableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            showAlert("select one");
            return;
        }
        list.remove(selected);
        BinaryFileUtil.save("schedules.bin", list);
    }

    @FXML
    public void clearButtonOA() {
        selectEventCB.getSelectionModel().clearSelection();
        eventDateDP.setValue(null);
        eventTimeTF.clear();
    }
}
