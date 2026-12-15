package application;
	
import java.time.LocalDate;
import java.util.List;

import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class Main extends Application {
	
	
	private TextField studentIdField = new TextField();
	private TextField studentNameField = new TextField();
	private TextField courseCodeField = new TextField();
	private TextField courseNameField = new TextField();
	private ComboBox<String> semesterBox = new ComboBox<>();
	private DatePicker datePicker = new DatePicker();
	private TableView<Registration> tableView = new TableView<>();
	private Label statusLabel = new Label("");
	private RegistrationController controller;
	
	@Override
	public void start(Stage primaryStage) {
		
		controller = new RegistrationController(studentIdField, studentNameField, courseCodeField,
                courseNameField, semesterBox, datePicker, tableView, statusLabel);
		//BorderPane
		BorderPane root = new BorderPane();
		root.setPadding(new Insets(15));
		
		//Top
		Label titleLabel = new Label("Student Course Registration System");
		titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
		BorderPane.setMargin(titleLabel, new Insets(0,0,15,0));
		root.setTop(titleLabel);
		
		//Left
		VBox formBox = createForm();
		BorderPane.setMargin(formBox, new Insets(0,15,0,0));
		root.setLeft(formBox);
		
		//Center
		setupTable();
		root.setCenter(tableView);
		
		//Bottom
		BorderPane.setMargin(statusLabel, new Insets(12,0,0,0));
		root.setBottom(statusLabel);
		
		Scene scene = new Scene(root, 1000, 500);
		primaryStage.setTitle("Student Course Registration System");
		primaryStage.setScene(scene);
		primaryStage.show();
	
	}
	
	private VBox createForm() {
		GridPane grid = new GridPane();
		grid.setHgap(10);
		grid.setVgap(10);
		
		semesterBox.getItems().addAll("Fall", "Winter","Summer");
		semesterBox.setPromptText("Select Semester");
		datePicker.setPromptText("Select Date");
		
		grid.add(new Label("Student ID:"), 0, 0);
		grid.add(studentIdField, 1, 0);
		
		grid.add(new Label("Student Name:"), 0, 1);
		grid.add(studentNameField, 1, 1);
		
		grid.add(new Label("Course Code:"), 0, 2);
		grid.add(courseCodeField, 1, 2);
		
		grid.add(new Label("Course Name:"), 0, 3);
		grid.add(courseNameField, 1, 3);
		
		grid.add(new Label("Semester:"), 0, 4);
		grid.add(semesterBox, 1, 4);
		
		grid.add(new Label("Registration Date"), 0, 5);
		grid.add(datePicker, 1, 5);
		
		Button registerBtn = new Button("Register Student");
		registerBtn.setOnAction(e -> controller.handleRegister());
		
		
		Button viewBtn = new Button("View Registrations");
		viewBtn.setOnAction(e -> controller.handleViewRegistration());
		
		HBox buttonBox = new HBox(10, registerBtn, viewBtn);
		
		VBox formContainer = new VBox(15, grid, buttonBox);
		return formContainer;
	}
	
	private void setupTable() {
		TableColumn<Registration, Integer> idCol = new TableColumn<>("ID");
		idCol.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getRegistrationId()));
		
		TableColumn<Registration, String> studentIdCol = new TableColumn<>("Student ID");
		studentIdCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStudentId()));
		
		TableColumn<Registration, String> studentNameCol = new TableColumn<>("Student Name");
		studentNameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStudentname()));
		
		TableColumn<Registration, String> courseCodeCol = new TableColumn<>("Course Code");
		courseCodeCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCourseCode()));
		
		TableColumn<Registration, String> courseNameCol = new TableColumn<>("Course Name");
		courseNameCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCourseName()));
		
		TableColumn<Registration, String> semesterCol = new TableColumn<>("Semester");
		semesterCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getStudentname()));
		
		TableColumn<Registration, LocalDate> dateCol = new TableColumn<>("Registration Date");
		dateCol.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getRegistrationDate()));
		
		tableView.getColumns().addAll(List.of(idCol, studentIdCol, studentNameCol,courseCodeCol, courseNameCol, semesterCol, dateCol));
		
		
	}
	
	
	public static void main(String[] args) {
		launch(args);
	}
}
