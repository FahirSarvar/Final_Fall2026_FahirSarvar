package application;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {
	
	public void insertRegistration(Registration reg) throws SQLException{
		
		String sql = "INSERT INTO course_registration(student_id, student_name, "
				+ "course_code, course_name, semester, registration_date) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		
		try(Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)){
			
			stmt.setString(1, reg.getStudentId());
			stmt.setString(2, reg.getStudentname());
			stmt.setString(3, reg.getCourseCode());
			stmt.setString(4, reg.getCourseName());
			stmt.setString(5, reg.getSemester());
			stmt.setDate(6, Date.valueOf(reg.getRegistrationDate()));
			
			stmt.executeUpdate();
		}
	}
	
	public List<Registration> getAllRegistrations() throws SQLException {
		
		List<Registration> registrations = new ArrayList<>();
		
		String sql = "SELECT registration_id, student_id, student_name, course_code, course_name, "
				+ "semester, registration_date FROM course_registration ORDER BY registration_id DESC";
		
		try(Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()){
			
			while (rs.next()) {
				int id = rs.getInt("registration_id");
				String studentId = rs.getString("student_id");
				String studentName = rs.getString("student_name");
				String courseCode = rs.getString("course_code");
				String courseName = rs.getString("course_name");
				String semester = rs.getString("semester");
				Date sqlDate = rs.getDate("registration_date");
				LocalDate regDate = (sqlDate != null) ? sqlDate.toLocalDate() : null;
				
				Registration reg = new Registration(id, studentId, studentName, courseCode, courseName, semester, regDate );
				registrations.add(reg);
			}
		}
		return registrations;
	}

}
