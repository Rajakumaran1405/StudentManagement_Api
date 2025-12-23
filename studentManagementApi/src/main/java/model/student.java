package model;

public class student {
	private int id;
	private String name;
	private String course;
	public student() {}


	public student(int id, String name, String course) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}
	

}
