package Exercise;

	public class Student {
	    String id;
	    String name;
	    int age;
	    String course;
	    
	    public Student(String id, String name, int age, String course) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	        this.course = course;
	    }
	    
	    public void display() {
	        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age + ", Course: " + course);
	    }
	}
