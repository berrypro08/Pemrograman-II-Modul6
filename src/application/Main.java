package application;
	
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.VBox;
public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			TableView<Mahasiswa> tabel = new TableView<>();
			TableColumn<Mahasiswa, String> kolomNim = new TableColumn<>("NIM");
			kolomNim.setCellValueFactory(data ->
			    new javafx.beans.property.SimpleStringProperty(data.getValue().getNim())
			);

			TableColumn<Mahasiswa, String> kolomNama = new TableColumn<>("NAMA");
			kolomNama.setCellValueFactory(data ->
			    new javafx.beans.property.SimpleStringProperty(data.getValue().getNama())
			);
			
			kolomNim.setPrefWidth(150);
			kolomNama.setPrefWidth(200);
			
			tabel.getColumns().clear();
			tabel.getColumns().addAll(kolomNim, kolomNama);
			ObservableList<Mahasiswa> data = FXCollections.observableArrayList(
					new Mahasiswa(1,"Dani","0012"),
					new Mahasiswa(2,"Hafi","0013"),
					new Mahasiswa(3,"Izai","0014"),
					new Mahasiswa(4,"Fatih","0015"),
					new Mahasiswa(5,"Denny","0016"),
					new Mahasiswa(6,"Tibri","0017"),
					new Mahasiswa(7,"Vian","0018")
					);
			tabel.setItems(data);
			VBox layout = new VBox(tabel);
			BorderPane root = new BorderPane();
			root.setCenter(layout);
			Scene scene = new Scene(root,1280,720);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
