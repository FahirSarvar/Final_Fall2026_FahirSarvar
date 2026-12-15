package application;

import java.time.LocalDate;

public class Registration {
	
	private int registrationId;
	private String studentId;
	private String studentname;
	private String courseCode;
	private String courseName;
	private String semester;
	private LocalDate registrationDate;
	
	public Registration(String studentId, String studentname, String courseCode, String courseName, String semester,
			LocalDate registrationDate) {
		super();
		this.studentId = studentId;
		this.studentname = studentname;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.semester = semester;
		this.registrationDate = registrationDate;
	}
	
	public Registration(int registrationId, String studentId, String studentname, String courseCode,
			String courseName, String semester, LocalDate registrationDate) {

		this.registrationId = registrationId;
		this.studentId = studentId;
		this.studentname = studentname;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.semester = semester;
		this.registrationDate = registrationDate;
	}
	
	
	public int getRegistrationId() {
		return registrationId;
	}
	public String getStudentId() {
		return studentId;
	}
	public String getStudentname() {
		return studentname;
	}
	public String getCourseCode() {
		return courseCode;
	}
	public String getCourseName() {
		return courseName;
	}
	public String getSemester() {
		return semester;
	}
	public LocalDate getRegistrationDate() {
		return registrationDate;
	}
}