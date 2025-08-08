package todolist;

public class ToDoList {
	private String info;
	private boolean isCompleted;
	
	
	public ToDoList(String info, boolean isCompleted) {
		super();
		this.info = info;
		this.isCompleted = isCompleted;
	}
	
	
	public String getInfo() {
		return info;
	}
	
	public boolean isCompleted() {
		return isCompleted;
	}
	
	public void markCompleted() {
		this.isCompleted=true;
	}

	@Override
	public String toString() {
		return (isCompleted ? "Completed : ": "Not Completed : ")+info;
	}
	
	
}
