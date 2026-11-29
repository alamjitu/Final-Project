package com.example.demo.controller;

import com.example.demo.model.Department;
import com.example.demo.util.BinaryFileUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ManageDepartmentsController {

    @FXML private TextField departmentIdTF;
    @FXML private TextField departmentNameTF;
    @FXML private TextArea descriptionTF;
    @FXML private TextField filterTF;
    @FXML private TableView<Department> tableView;
    @FXML private TableColumn idTC;
    @FXML private TableColumn nameTC;
    @FXML private TableColumn descTC;

    ObservableList<Department> list = FXCollections.observableArrayList();
    FilteredList<Department> filtered;

    @FXML
    public void initialize() {
        idTC.setCellValueFactory(new PropertyValueFactory<>("departmentId"));
        nameTC.setCellValueFactory(new PropertyValueFactory<>("name"));
        descTC.setCellValueFactory(new PropertyValueFactory<>("description"));

        List temp = BinaryFileUtil.load("departments.bin");
        if(temp != null) list.addAll(temp);

        filtered = new FilteredList<>(list, p -> true);
        tableView.setItems(filtered);

        // filter
        filterTF.textProperty().addListener((obs, oldV, newV) -> {
            filtered.setPredicate(d -> {
                if(newV == null || newV.isEmpty()) return true;
                String s = newV.toLowerCase();
                if(String.valueOf(d.getDepartmentId()).contains(s)) return true;
                if(d.getDepartmentName().toLowerCase().contains(s)) return true;
                if(d.getDescription().toLowerCase().contains(s)) return true;
                return false;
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
        String idStr = departmentIdTF.getText().trim();
        String name = departmentNameTF.getText().trim();
        String desc = descriptionTF.getText().trim();

        if(idStr.isEmpty()){
            showAlert("enter department id");
            return;
        }

        int id = 0;
        try{
            id = Integer.parseInt(idStr);
        }catch(Exception e){
            showAlert("id must be number");
            return;
        }

        if(name.isEmpty()){
            showAlert("enter name");
            return;
        }
        if(desc.isEmpty()){
            showAlert("enter description");
            return;
        }

        // check duplicate
        for(Department d : list){
            if(d.getDepartmentId() == id){
                showAlert("id already exists");
                return;
            }
        }

        Department d = new Department(id, name, desc);
        list.add(d);
        BinaryFileUtil.save("departments.bin", list);

        Alert ok = new Alert(Alert.AlertType.INFORMATION);
        ok.setContentText("added");
        ok.showAndWait();

        departmentIdTF.clear();
        departmentNameTF.clear();
        descriptionTF.clear();
    }

    @FXML
    public void deleteButtonOA() {
        Department selected = tableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            showAlert("select one first");
            return;
        }
        list.remove(selected);
        BinaryFileUtil.save("departments.bin", list);
    }

    @FXML
    public void clearButtonOA() {
        departmentIdTF.clear();
        departmentNameTF.clear();
        descriptionTF.clear();
    }
}
