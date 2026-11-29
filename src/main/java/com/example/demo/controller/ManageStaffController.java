package com.example.demo.controller;

import com.example.demo.model.Staff;
import com.example.demo.util.BinaryFileUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageStaffController {

    @FXML private TextField staffIdTF;
    @FXML private TextField staffNameTF;
    @FXML private TextField designationTF;
    @FXML private TextField phoneNumberTF;
    @FXML private TextField emailTF;
    @FXML private TextField filterTF;
    @FXML private TableView<Staff> tableView;
    @FXML private TableColumn idTC;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn designationTC;
    @FXML private TableColumn phoneTC;
    @FXML private TableColumn emailTC;

    ObservableList<Staff> list = FXCollections.observableArrayList();
    FilteredList<Staff> filtered;

    @FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        designationTC.setCellValueFactory(new PropertyValueFactory<>("designation"));
        phoneTC.setCellValueFactory(new PropertyValueFactory<>("phone"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));

        List temp = BinaryFileUtil.load("staff.bin");
        if(temp != null) list.addAll(temp);

        filtered = new FilteredList<>(list, p -> true);
        tableView.setItems(filtered);

        filterTF.textProperty().addListener((o, oldV, newV) -> {
            filtered.setPredicate(s -> {
                if(newV == null || newV.isEmpty()) return true;
                String low = newV.toLowerCase();
                return s.getStaffId().toLowerCase().contains(low)
                        || s.getStaffName().toLowerCase().contains(low)
                        || s.getDesignation().toLowerCase().contains(low);
            });
        });
    }

    public void showAlert(String msg){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }

    @FXML
    public void addButtonOA() {
        String id = staffIdTF.getText().trim();
        String name = staffNameTF.getText().trim();
        String des = designationTF.getText().trim();
        String phone = phoneNumberTF.getText().trim();
        String email = emailTF.getText().trim();

        if(id.isEmpty()){
            showAlert("enter staff id");
            return;
        }
        if(name.isEmpty()){
            showAlert("enter name");
            return;
        }
        if(des.isEmpty()){
            showAlert("enter designation");
            return;
        }
        if(phone.length() != 11){
            showAlert("phone must be 11 digits");
            return;
        }
        if(email.isEmpty() || !email.contains("@")){
            showAlert("enter valid email");
            return;
        }

        for(Staff s : list){
            if(s.getStaffId().equalsIgnoreCase(id)){
                showAlert("id already used");
                return;
            }
        }

        Staff staff = new Staff(id, name, des, phone, email);
        list.add(staff);
        BinaryFileUtil.save("staff.bin", list);

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setContentText("staff added");
        ok.showAndWait();

        staffIdTF.clear();
        staffNameTF.clear();
        designationTF.clear();
        phoneNumberTF.clear();
        emailTF.clear();
    }

    @FXML
    public void deleteButtonOA() {
        Staff selected = tableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            showAlert("select first");
            return;
        }
        list.remove(selected);
        BinaryFileUtil.save("staff.bin", list);
    }

    @FXML
    public void clearButtonOA() {
        staffIdTF.clear();
        staffNameTF.clear();
        designationTF.clear();
        phoneNumberTF.clear();
        emailTF.clear();
    }
}
