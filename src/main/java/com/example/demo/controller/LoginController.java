package com.example.demo.controller;

import com.example.demo.model.UserAccount;
import com.example.demo.util.BinaryFileUtil;
import com.example.demo.util.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class LoginController {

    @FXML
    private TextField userIdTF;
    @FXML
    private PasswordField passwordTF;
    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {
        // create default users if needed
        List users = BinaryFileUtil.load("users.bin");
        if(users == null || users.size() == 0){
            users = new ArrayList();
            UserAccount admin = new UserAccount("admin","System Admin","admin@academy.edu","01711111111","Academic Administrator","admin123");
            UserAccount coord = new UserAccount("coord","Event Coord","coord@academy.edu","01722222222","Event Coordinator","coord123");
            users.add(admin);
            users.add(coord);
            BinaryFileUtil.save("users.bin", users);
        }
    }

    @FXML
    public void loginButtonOA() {
        errorLabel.setText("");
        String id = userIdTF.getText().trim();
        String pass = passwordTF.getText();

        if(id.equals("")){
            errorLabel.setText("enter user id");
            return;
        }
        if(pass.equals("")){
            errorLabel.setText("enter password");
            return;
        }

        List users = BinaryFileUtil.load("users.bin");
        boolean ok = false;

        for(int i=0; i<users.size(); i++){
            UserAccount u = (UserAccount) users.get(i);
            if(u.getUserId().equalsIgnoreCase(id) && u.getPassword().equals(pass)){
                SessionManager.setUser(u);
                ok = true;

                try{
                    String fxml;
                    if(SessionManager.isAdmin()){
                        fxml = "/com/example/demo/AdminDashboard.fxml";
                    }else{
                        fxml = "/com/example/demo/CoordinatorDashboard.fxml";
                    }
                    Parent root = FXMLLoader.load(getClass().getResource(fxml));
                    Stage stage = (Stage) userIdTF.getScene().getWindow();
                    stage.setScene(new Scene(root, 900, 650));
                    stage.setTitle(u.getRole());
                    stage.centerOnScreen();
                }catch(Exception e){
                    errorLabel.setText("error loading page");
                    e.printStackTrace();
                }
                break;
            }
        }

        if(ok == false){
            errorLabel.setText("wrong id or password");
        }
    }

    @FXML
    public void clearButtonOA() {
        userIdTF.setText("");
        passwordTF.setText("");
        errorLabel.setText("");
    }
}
