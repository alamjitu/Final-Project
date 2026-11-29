package com.example.demo.controller;

import com.example.demo.model.AcademyInfo;
import com.example.demo.util.BinaryFileUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageAcademyInfoController {

    @FXML private TextField academyNameTF;
    @FXML private TextField phoneNumberTF;
    @FXML private TextField emailTF;
    @FXML private TextField academyAddressTF;
    @FXML private TableView<AcademyInfo> tableView;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn phoneTC;
    @FXML private TableColumn emailTC;
    @FXML private TableColumn addressTC;

    ObservableList<AcademyInfo> list = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        nameTC.setCellValueFactory(new PropertyValueFactory<>("academyName"));
        phoneTC.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));
        addressTC.setCellValueFactory(new PropertyValueFactory<>("academyAddress"));

        List temp = BinaryFileUtil.load("academy.bin");
        if(temp != null){
            list.addAll(temp);
        }
        tableView.setItems(list);

        tableView.getSelectionModel().selectedItemProperty().addListener((a,b,c)->{
            if(c != null){
                academyNameTF.setText(c.getAcademyName());
                phoneNumberTF.setText(c.getPhoneNumber());
                emailTF.setText(c.getEmail());
                academyAddressTF.setText(c.getAcademyAddress());
            }
        });
    }

    public void showAlert(String msg){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(msg);
        a.showAndWait();
    }

    @FXML
    public void saveButtonOA() {
        String name = academyNameTF.getText().trim();
        String phone = phoneNumberTF.getText().trim();
        String email = emailTF.getText().trim();
        String address = academyAddressTF.getText().trim();

        if(name.isEmpty()){
            showAlert("enter academy name");
            return;
        }
        if(phone.length() != 11){
            showAlert("phone must be 11 digit");
            return;
        }
        if(email.isEmpty() || email.contains("@") == false){
            showAlert("enter valid email");
            return;
        }
        if(address.isEmpty()){
            showAlert("enter address");
            return;
        }

        list.clear();
        AcademyInfo info = new AcademyInfo(name, phone, email, address);
        list.add(info);
        BinaryFileUtil.save("academy.bin", list);

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setContentText("saved successfully");
        ok.showAndWait();

        academyNameTF.clear();
        phoneNumberTF.clear();
        emailTF.clear();
        academyAddressTF.clear();
    }

    @FXML
    public void clearButtonOA() {
        academyNameTF.clear();
        phoneNumberTF.clear();
        emailTF.clear();
        academyAddressTF.clear();
    }
}
