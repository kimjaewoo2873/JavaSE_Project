package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

public class Student {
	private String studentId;
	private String name;
	private String major;
	private int grade;
	
	public Student() { 
	
	}
	
	public Student(String studentId, String name, String major, int grade) throws InvalidGradeException {
		this.studentId = studentId;
		this.name = name;
		this.major = major;
		this.setGrade(grade);
	}
	
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	
	public String getStudentId() {
		return studentId;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setMajor(String major) {
		this.major = major;
	}
	
	public String getMajor() {
		return major;
	}
	
	public void setGrade(int grade) throws InvalidGradeException {
		if(grade >= 5 || grade <= 0) {
			System.out.println(grade + "학년으로 변경");
			throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다.");
		}
		this.grade = grade;
	}
	
	public int getGrade() {
		return grade;
	}
}
