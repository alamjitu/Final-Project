package com.example.demo.controller;

import com.example.demo.util.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class CoordinatorDashboardController {

    @FXML private Label welcomeLabel;
    @FXML private StackPane contentPane;

    @FXML
    public void initialize() {
        if(SessionManager.getUser() != null){
            welcomeLabel.setText("Welcome " + SessionManager.getUser().getFullName());
        }
        showCreateEvents();
    }

    private void load(String path){
        try{
            Parent p = FXMLLoader.load(getClass().getResource(path));
            contentPane.getChildren().clear();
            contentPane.getChildren().add(p);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    public void showCreateEvents(){
        load("/com/example/demo/CreateEventsView.fxml");
    }

    @FXML
    public void showUpdateEvents(){
        load("/com/example/demo/UpdateEventView.fxml");
    }

    @FXML
    public void showSchedules(){
        load("/com/example/demo/ManageSchedulesView.fxml");
    }

    @FXML
    public void showViewDetails(){
        load("/com/example/demo/ViewEventDetailsView.fxml");
    }

    @FXML
    public void logoutButtonOA(){
        SessionManager.logout();
        try{
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/demo/LoginView.fxml"));
            Stage st = (Stage) welcomeLabel.getScene().getWindow();
            st.setScene(new Scene(root, 450, 350));
            st.setTitle("Login");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
