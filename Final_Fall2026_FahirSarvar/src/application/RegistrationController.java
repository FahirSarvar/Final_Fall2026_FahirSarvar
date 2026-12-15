package application;

import java.sql.SQLException;
import java.time.LocalDate;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class RegistrationController {
	
	 private TextField studentIdField;
	 private TextField studentNameField;
	 private TextField courseCodeField;
	 private TextField courseNameField;
	 private ComboBox<String> semesterBox;
	 private DatePicker datePicker;
	 private TableView<Registration> tableView;
	 private Label statusLabel;

	 private RegistrationDAO dao = new RegistrationDAO();
	 
	 
	 public RegistrationController(TextField studentIdField, TextField studentNameField, TextField courseCodeField,
				TextField courseNameField, ComboBox<String> semesterBox, DatePicker datePicker,
				TableView<Registration> tableView, Label statusLabel) {
			super();
			this.studentIdField = studentIdField;
			this.studentNameField = studentNameField;
			this.courseCodeField = courseCodeField;
			this.courseNameField = courseNameField;
			this.semesterBox = semesterBox;
			this.datePicker = datePicker;
			this.tableView = tableView;
			this.statusLabel = statusLabel;
			
		}
	 
	 
	 
	 public void handleRegister() {
		 try {
			 String studentId = studentIdField.getText().trim();
	         String studentName = studentNameField.getText().trim();
	         String courseCode = courseCodeField.getText().trim();
	         String courseName = courseNameField.getText().trim();
	         String semester = semesterBox.getValue();
	         LocalDate regDate = datePicker.getValue();
	         
	         if (studentId.isEmpty()) {
	                throw new IllegalArgumentException("Student ID is required.");
	         }if (studentName.isEmpty()) {
	                throw new IllegalArgumentException("Student Name is required.");
	         }if (courseCode.isEmpty()) {
	                throw new IllegalArgumentException("Course Code is required.");
	         }if (courseName.isEmpty()) {
	                throw new IllegalArgumentException("Course Name is required.");
	         }if (semester == null || semester.isBlank()) {
	                throw new IllegalArgumentException("Please select a semester.");
	         }if (regDate == null) {
	                throw new IllegalArgumentException("Please select a valid registration date.");
	         }
	         
	         Registration reg = new Registration(studentId, studentName, courseCode, courseName, semester, regDate);
	         dao.insertRegistration(reg);
	         
	         statusLabel.setStyle("-fx-text-fill: green;");
	         statusLabel.setText("Registration saved successfully.");
	         clearForm();
			 
		 	 }catch(IllegalArgumentException e) {
		 		statusLabel.setStyle("-fx-text-fill: red;");
		        statusLabel.setText("Validate error: " + e.getMessage());
			 }catch(SQLException e) {
				 statusLabel.setStyle("-fx-text-fill: red;");
			        statusLabel.setText("Database error: " + e.getMessage());
			 }catch(Exception e) {
				 statusLabel.setStyle("-fx-text-fill: red;");
			     statusLabel.setText("Unexpected error: " + e.getMessage());
			 }
	 }
	 
	 public void handleViewRegistration() {
		 
		 statusLabel.setStyle("-fx-text-fill: black;");
		 statusLabel.setText("Loading registration...");
		 
		 LoadRegistration task = new LoadRegistration(dao, tableView, statusLabel);
		 Thread thread = new Thread(task);
		 thread.setDaemon(true);
		 thread.start();
	 }
	 
	 
	 private void clearForm() {
		 studentIdField.clear();
	     studentNameField.clear();
	     courseCodeField.clear();
	     courseNameField.clear();
	     semesterBox.setValue(null);
	     datePicker.setValue(null);
	 }
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
}
