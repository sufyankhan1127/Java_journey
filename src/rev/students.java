package rev;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


//1,arjun,bba,876
//2,raghav,bca,654
public class students {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		String [] students=takeinput(scan);
		HashMap<Integer,studentsss> map=Buildstudentmap(students);
		while(true) {
			displayoperations();
			
			int op=scan.nextInt();
			if(op==1) {
				displaybuiltmap(map);
			}
			else if(op==2) {
				addStudent(map, scan);
			}
			else if(op==4) {
				deletestudent(map, scan);
			}
			else if(op==3) {
				updatestudent(map, scan);
			}
			else {
				break;
			}
		}
		
		
		
		
	}
	
	public static void displaybuiltmap(HashMap<Integer,studentsss> map) {
		for(Map.Entry<Integer,studentsss> s:map.entrySet()) {

			System.out.println("student id " + s.getKey()+ "values "+ s.getValue());

		}
	}
	
	public static void displayoperations() {
		System.out.println("+++STUDENT MANAGEMENT SYSTEM+++");
		System.out.println("1. Displaystudents");
		System.out.println("2. Add student");
		System.out.println("3. Update student");
		System.out.println("4. Delete student");
		System.out.println("Enter the operation you want to perform: ");
	}
	
	public static String[] takeinput(Scanner scan) {
		System.out.println("Enter the number of students you want to add :");
		int n=scan.nextInt();
		scan.nextLine();
		String[] ar=new String[n];
		for(int i=0;i<n;i++) {
			ar[i]=scan.nextLine();
		}
		
		return ar;
	}
	
	public static HashMap<Integer, studentsss> Buildstudentmap(String [] students ) {
		HashMap<Integer, studentsss> build=new HashMap<Integer, studentsss>();
		
		for(int i=0;i<students.length;i++) {
			String[] csv=students[i].split(",");
			
			int id=Integer.parseInt(csv[0]);
			String name=csv[1];
			String course=csv[2];
			int totalmarks=Integer.parseInt(csv[3]);
			studentsss st=new studentsss(id,name,course,totalmarks);
			build.put(id, st);
		}
		
		return build;
	}

	public static HashMap<Integer,studentsss> addStudent(HashMap<Integer,studentsss> map,Scanner scan){
		System.out.println("Enter the id :");
		int addid=scan.nextInt();
		scan.nextLine();

		if(map.containsKey(addid)) {
			System.out.println("Id already exists in the DB");
		}
		else {
			System.out.println("Enter the attributes for the new addition");
			System.out.println("Enter the name for id: "+addid);
			String newname=scan.nextLine();
			System.out.println("Enter the course for id: "+addid);
			String newcourse=scan.nextLine();
			System.out.println("Enter the totalmarks for id: "+addid);
			int totalmarks=scan.nextInt();

			studentsss s1=new studentsss(addid,newname,newcourse,totalmarks);
			map.put(addid, s1);
		}


		return map;
	}
	
	public static HashMap<Integer,studentsss> deletestudent(HashMap<Integer,studentsss> map,Scanner scan){
		System.out.println("Enter the id for delete:");
		int delid=scan.nextInt();
		scan.nextLine();

		if(map.containsKey(delid)) {
			map.remove(delid);
			System.out.println("Student deleted successfully");
		}
		else {
			System.out.println("Invalid student Id OR student Id not found");
		}


		return map;
	}
	
	public static HashMap<Integer,studentsss> updatestudent(HashMap<Integer,studentsss> map,Scanner scan){
		System.out.println("Enter the id for update:");
		int updid=scan.nextInt();
		scan.nextLine();

		if(map.containsKey(updid)) {
			System.out.println("Enter the attribute you want to update");
			System.out.println("1.Name");
			System.out.println("2.Course");
			System.out.println("3.Total Marks");
			int input=scan.nextInt();
			scan.nextLine();
			studentsss s=map.get(updid);
			if(input==1) {
				System.out.println("Enter the updated name");
				String newname=scan.nextLine();
				s.setName(newname);
			}
			else if(input==2) {
				System.out.println("Enter the updated Course");
				String newCourse=scan.nextLine();
				s.setCourse(newCourse);
			}
			
			else if(input==3) {
				System.out.println("Enter the updated marks");
				int totalmarks=scan.nextInt();
				s.setTotalmarks(totalmarks);
			}
			System.out.println("Student updated successfully");
		}
		else {
			System.out.println("Invalid student Id OR student Id not found");
		}


		return map;
	}


}

class studentsss{
	int id;
	String name;
	String course;
	int totalmarks;
	
	public studentsss() {
		// TODO Auto-generated constructor stub
	}

	public static studentsss get(int updid) {
		// TODO Auto-generated method stub
		return null;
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

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public int getTotalmarks() {
		return totalmarks;
	}

	public void setTotalmarks(int totalmarks) {
		this.totalmarks = totalmarks;
	}

	@Override
	public String toString() {
		return "name=" + name + ", course=" + course + ", totalmarks=" + totalmarks;
	}

	public studentsss(int id, String name, String course, int totalmarks) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
		this.totalmarks = totalmarks;
	}
	
	
}
