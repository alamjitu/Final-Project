import com.example.demo.Login;
import com.example.demo.ManagerLogin;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.w3c.dom.Text;

import java.util.ArrayList;

public class ManagerLoginViewController {
    @javafx.fxml.FXML
    private TableColumn<Integer, ManagerLogin> idcol;
    @javafx.fxml.FXML
    private TextField id2Textfield;
    @javafx.fxml.FXML
    private TextField password2Textfield;
    @javafx.fxml.FXML
    private Label errorMessaGE;
    @javafx.fxml.FXML
    private Text password2;
    @javafx.fxml.FXML
    private TableView<ManagerLogin> loginTableview;
    @javafx.fxml.FXML
    private TableColumn<String,ManagerLogin> passwordcol;


    private ArrayList<Login> LoginList=new ArrayList<>();
    @javafx.fxml.FXML
    private Label errorMessage;


    @javafx.fxml.FXML
    public void initialize() {
        idcol.setCellValueFactory(new PropertyValueFactory<>("idType"));
        passwordcol.setCellValueFactory(new PropertyValueFactory<>("passwordType"));
    }


    @javafx.fxml.FXML
    public void loginButton() {
        try{
            int id=Integer.parseInt(id2Textfield.getText());

        }catch(Exception e){

            errorMessage.setText("id must be a integer!");
            return;
        }
        Login a=new Login(
                password2Textfield.getText(),
                Integer.parseInt(id2Textfield.getText())


        );
        LoginList.add(a);
        loginTableview.getItems().clear();
        loginTableview.getItems().addAll(LoginList);
    }


}


