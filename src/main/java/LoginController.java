import com.example.demo.Login;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javax.swing.*;
import java.util.ArrayList;

public class LoginController {
    @javafx.fxml.FXML
    private TextField passwordTextfield;
    @javafx.fxml.FXML
    private TableColumn<Login,Integer> idColoumn;
    @javafx.fxml.FXML
    private TableColumn<Login,String> passwordColoumn;
    @javafx.fxml.FXML
    private TextField idTextfield;
    @javafx.fxml.FXML
    private TableView <Login>loginTableView;




    private ArrayList<Login>LoginList=new ArrayList<>();
    @javafx.fxml.FXML
    private Label errorMessage;


    @javafx.fxml.FXML
    public void initialize() {
        idColoumn.setCellValueFactory(new PropertyValueFactory<>("idType"));
        passwordColoumn.setCellValueFactory(new PropertyValueFactory<>("passwordType"));
    }


    @javafx.fxml.FXML
    public void loginButton() {
        try{
            int id=Integer.parseInt(idTextfield.getText());

        }catch(Exception e){

            errorMessage.setText("id must be a integer!");
            return;
        }
        Login a=new Login(
                passwordTextfield.getText(),
                Integer.parseInt(idTextfield.getText())


        );
        LoginList.add(a);
        loginTableView.getItems().clear();
        loginTableView.getItems().addAll(LoginList);
    }


}
