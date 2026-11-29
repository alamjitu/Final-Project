import com.example.demo.Login;
import com.example.demo.createAndUpdate;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

import static jdk.jfr.internal.tool.Command.title;

public class CreateAndUpdateController {
    @javafx.fxml.FXML
    private TextField descriptionTextfield;
    @javafx.fxml.FXML
    private TableView<createAndUpdate> modificationTableView;
    @javafx.fxml.FXML
    private TableColumn<String,createAndUpdate> descriptionColoumn;
    @javafx.fxml.FXML
    private TableColumn<LocalDate, createAndUpdate> timeColoumn;
    @javafx.fxml.FXML
    private TableColumn<String, createAndUpdate> titleColoumn;
    @javafx.fxml.FXML
    private TextField titleTextfield;
    private ArrayList<createAndUpdate> createAndUpdateArrayList=new ArrayList<>();
    @javafx.fxml.FXML
    private DatePicker timeDatepicker;


    @javafx.fxml.FXML
    public void initialize() {
        descriptionColoumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        timeColoumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        titleColoumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        createAndUpdateArrayList=new ArrayList<>();

    }



    @javafx.fxml.FXML
    public void createAndUpdateButton() {
        String description=descriptionTextfield.getText();
        LocalDate time=timeDatepicker.getValue();
//        String title, String description, LocalDate date)


        createAndUpdate at=new createAndUpdate(title,description,date);
        createAndUpdateArrayList.add(at);
    }
}
