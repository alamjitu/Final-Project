import com.example.demo.reviewCulturalEvent;
import com.example.demo.reviewcourses;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class ReviewCulturalEventController {
    @javafx.fxml.FXML
    private TableColumn<String,reviewCulturalEvent> musicalEventColoumn;
    @javafx.fxml.FXML
    private TableColumn<String,reviewCulturalEvent> danceEventColoumn;
    @javafx.fxml.FXML
    private TableView<reviewCulturalEvent> eventTableView;
    @javafx.fxml.FXML
    private ComboBox<String> danceEventCombobox;
    @javafx.fxml.FXML
    private ComboBox<String> musicalEventCombobox;
    private ArrayList<reviewCulturalEvent> reviewCulturalEventsList;

    @javafx.fxml.FXML
    public void initialize() {
        musicalEventColoumn.setCellValueFactory(new PropertyValueFactory<>("musicalEvent"));
        danceEventColoumn.setCellValueFactory(new PropertyValueFactory<>("danceEvent"));
        musicalEventCombobox.getItems().addAll("Guiter","Drum");
        danceEventCombobox.getItems().addAll("bands","ballet barres");
    }

    @javafx.fxml.FXML
    public void reviewAndAddEventButton() {
        String bachelorsCourse=musicalEventCombobox.getValue();
        String mastersCourses=danceEventCombobox.getValue();

        if(danceEventCombobox.equals(musicalEventCombobox)){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("mastersCourse and bachelorsCourse must be different");
            a.showAndWait();
            return;
        }
        reviewCulturalEvent at= new reviewCulturalEvent(bachelorsCourse,mastersCourses);
        reviewCulturalEventsList.add(at);
    }
}


