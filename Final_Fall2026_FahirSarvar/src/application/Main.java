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
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.image.Image;


public class Main extends Application {
	
	
	private TextField studentIdField = new TextField();
	private TextField studentNameField = new TextField();
	private TextField courseCodeField = new TextField();
	private TextField courseNameField = new TextField();
	private ComboBox<String> semesterBox = new ComboBox<>();
	private DatePicker datePicker = new DatePicker();
	private TableView<Registration> tableView = new TableView<>();
	private Label statusLabel = new Label("Ready");
	private RegistrationController controller;
	
	@Override
	public void start(Stage primaryStage) {
		
		controller = new RegistrationController(studentIdField, studentNameField, courseCodeField,
                courseNameField, semesterBox, datePicker, tableView, statusLabel);
		//BorderPane
		BorderPane root = new BorderPane();
		root.setStyle("-fx-background-color: #F4F6F9; ");
		
		//Top
		ImageView logoView = new ImageView(new Image("file:logo.png"));
		logoView.setFitHeight(40);
		logoView.setPreserveRatio(true);
		Label titleLabel = new Label("Student Course Registration System");
		titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");
		HBox header = new HBox(12, logoView, titleLabel);
		header.setAlignment(Pos.CENTER_LEFT);
		header.setPadding(new Insets(15,20,15,20));
		header.setStyle("-fx-background-color: #163F76;");
		root.setTop(header);
		
		//Left
		VBox formBox = createForm();
		BorderPane.setMargin(formBox, new Insets(0,15,0,0));
		root.setLeft(formBox);
		
		//Center
		setupTable();
		root.setCenter(tableView);
		
		//Bottom
		
		statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #333333;");

		HBox statusBar = new HBox(statusLabel);
		statusBar.setPadding(new Insets(10, 16, 10, 16));
		statusBar.setStyle("-fx-background-color: #EEF2F7; -fx-border-color: #D1D9E6; -fx-border-width: 1 0 0 0;");
		root.setBottom(statusBar);
		
		
		Scene scene = new Scene(root, 1050, 500);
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
		
		registerBtn.setStyle("-fx-background-color: #217A2B; -fx-text-fill: white; -fx-font-weight: bold;");
		viewBtn.setStyle("-fx-background-color: #1A62B8; -fx-text-fill: white; -fx-font-weight: bold;");
		
		HBox buttonBox = new HBox(10, registerBtn, viewBtn);
		
	
		VBox formBox = new VBox(15, grid, buttonBox);
		formBox.setPadding(new Insets(15));
		formBox.setStyle("-fx-background-color: white; -fx-border-color: #D1D9E6; -fx-border-radius: 6; -fx-background-radius: 6;");
		return formBox;
	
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
		semesterCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSemester()));
		
		TableColumn<Registration, LocalDate> dateCol = new TableColumn<>("Registration Date");
		dateCol.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getRegistrationDate()));
		
		tableView.getColumns().addAll(List.of(idCol, studentIdCol, studentNameCol,courseCodeCol, courseNameCol, semesterCol, dateCol));
		tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
		
		
	}
	
	
	public static void main(String[] args) {
		launch(args);
	}
}
