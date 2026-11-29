import com.example.demo.reviewcourses;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class ReviewCoursesController {
    @javafx.fxml.FXML
    private TableColumn<reviewcourses,String> bachelorsCourseColoumn;
    @javafx.fxml.FXML
    private ComboBox<String> mastersCombobox;
    @javafx.fxml.FXML
    private TableColumn<reviewcourses,String> mastersCourseColoumn;
    @javafx.fxml.FXML
    private ComboBox<String> bachelorsCombobox;
    private ArrayList<reviewcourses>reviewcoursesList;

    @javafx.fxml.FXML
    public void initialize() {
        bachelorsCourseColoumn.setCellValueFactory(new PropertyValueFactory<>("bachelorsCourse"));
        mastersCourseColoumn.setCellValueFactory(new PropertyValueFactory<>("mastersCourse"));
        bachelorsCombobox.getItems().addAll("English","journalism");
        mastersCombobox.getItems().addAll("Physics","Chemestry");
    }

    @javafx.fxml.FXML
    public void validateAndReviewButton() {
        String bachelorsCourse=bachelorsCombobox.getValue();
        String mastersCourses=mastersCombobox.getValue();

        if(mastersCourses.equals(bachelorsCourse)){
            Alert a=new Alert(Alert.AlertType.ERROR);
            a.setContentText("mastersCourse and bachelorsCourse must be different");
            a.showAndWait();
            return;
        }
        reviewcourses at= new reviewcourses(bachelorsCourse,mastersCourses);
        reviewcoursesList.add(at);
    }
}
