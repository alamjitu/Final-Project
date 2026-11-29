package com.example.demo.controller;

import com.example.demo.model.UserAccount;
import com.example.demo.util.BinaryFileUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageUsersController {

    @FXML private TextField userIdTF;
    @FXML private TextField fullNameTF;
    @FXML private TextField emailTF;
    @FXML private TextField phoneNumberTF;
    @FXML private ComboBox<String> roleCB;
    @FXML private PasswordField passwordTF;
    @FXML private TextField filterTF;
    @FXML private TableView<UserAccount> tableView;
    @FXML private TableColumn userIdTC;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn emailTC;
    @FXML private TableColumn phoneTC;
    @FXML private TableColumn roleTC;

    ObservableList<UserAccount> list = FXCollections.observableArrayList();
    FilteredList<UserAccount> filtered;

    @FXML
    public void initialize() {
        roleCB.getItems().add("Academic Administrator");
        roleCB.getItems().add("Event Coordinator");

        userIdTC.setCellValueFactory(new PropertyValueFactory<>("userId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailTC.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneTC.setCellValueFactory(new PropertyValueFactory<>("phone"));
        roleTC.setCellValueFactory(new PropertyValueFactory<>("role"));

        List temp = BinaryFileUtil.load("users.bin");
        if(temp != null) list.addAll(temp);

        filtered = new FilteredList<>(list, p -> true);
        tableView.setItems(filtered);

        filterTF.textProperty().addListener((o, oldV, newV) -> {
            filtered.setPredicate(u -> {
                if(newV == null || newV.isEmpty()) return true;
                String s = newV.toLowerCase();
                return u.getUserId().toLowerCase().contains(s)
                        || u.getFullName().toLowerCase().contains(s)
                        || u.getRole().toLowerCase().contains(s);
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
        String id = userIdTF.getText().trim();
        String name = fullNameTF.getText().trim();
        String email = emailTF.getText().trim();
        String phone = phoneNumberTF.getText().trim();
        String role = roleCB.getValue();
        String pass = passwordTF.getText();

        if(id.isEmpty()){
            showAlert("enter user id");
            return;
        }
        if(name.isEmpty()){
            showAlert("enter full name");
            return;
        }
        if(email.isEmpty() || email.contains("@") == false){
            showAlert("enter valid email");
            return;
        }
        if(phone.length() != 11){
            showAlert("phone 11 digits");
            return;
        }
        if(role == null){
            showAlert("select role");
            return;
        }
        if(pass.length() < 6){
            showAlert("password at least 6 char");
            return;
        }

        for(UserAccount u : list){
            if(u.getUserId().equalsIgnoreCase(id)){
                showAlert("user id already exists");
                return;
            }
        }

        UserAccount user = new UserAccount(id, name, email, phone, role, pass);
        list.add(user);
        BinaryFileUtil.save("users.bin", list);

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setContentText("user added");
        ok.showAndWait();

        userIdTF.clear();
        fullNameTF.clear();
        emailTF.clear();
        phoneNumberTF.clear();
        roleCB.getSelectionModel().clearSelection();
        passwordTF.clear();
    }

    @FXML
    public void deleteButtonOA() {
        UserAccount selected = tableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            showAlert("select a user");
            return;
        }
        if(selected.getUserId().equalsIgnoreCase("admin")){
            showAlert("cant delete admin");
            return;
        }
        list.remove(selected);
        BinaryFileUtil.save("users.bin", list);
    }

    @FXML
    public void clearButtonOA() {
        userIdTF.clear();
        fullNameTF.clear();
        emailTF.clear();
        phoneNumberTF.clear();
        roleCB.getSelectionModel().clearSelection();
        passwordTF.clear();
    }
}
