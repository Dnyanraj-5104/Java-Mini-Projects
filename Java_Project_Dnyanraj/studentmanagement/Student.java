package studentmanagement;

public class Student {
	private int id,year;
	private String name,branch;
	private float cgpa;	
	
	public Student(int id, String name, int year, String branch, float cgpa) {
		super();
		this.id = id;
		this.name = name;
		this.year = year;
		this.branch = branch;
		this.cgpa = cgpa;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public float getCgpa() {
		return cgpa;
	}
	public void setCgpa(float cgpa) {
		this.cgpa = cgpa;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", year=" + year + ", branch=" + branch + ", cgpa=" + cgpa
				+ "]";
	}
	
	
	
}
