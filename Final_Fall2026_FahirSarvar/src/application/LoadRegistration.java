package application;

import java.sql.SQLException;
import java.util.List;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class LoadRegistration implements Runnable {
	
	private RegistrationDAO dao;
	private TableView<Registration> tableView;
	private Label statusLabel;
	
	public LoadRegistration(RegistrationDAO dao, TableView<Registration> tableView, Label statusLabel) {
		
		this.dao = dao;
		this.tableView = tableView;
		this.statusLabel = statusLabel;
	}
	
	@Override
	public void run() {
		
		try {
			List<Registration> registrations = dao.getAllRegistrations();
			
			Platform.runLater(() -> {
				tableView.getItems().setAll(registrations);
				statusLabel.setStyle("-fx-text-fill: green;");
				statusLabel.setText("Loaded " + registrations.size() + " registrations.");
			});
		} catch(SQLException e) {
			Platform.runLater(() -> {
				statusLabel.setStyle("-fx-text-fill: red;");
				statusLabel.setText("Database error: " + e.getMessage());
			});
		} catch(Exception e) {
			Platform.runLater(() -> {
				statusLabel.setStyle("-fx-text-fill: red;");
				statusLabel.setText("Unexpected error: " + e.getMessage());
			});
		}
	}
}
