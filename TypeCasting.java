package capg;
class Person{
	public static void main(String [] args) {
		System.out.println("Aditya");
	}
	String name;
	Person(){
		
	}
	Person(String name){
		this.name = name;
	}
}
class Student extends Person{
	int sid;
	Student(){
		
	}
	Student(int sid , String name){
		super(name);
		this.sid = sid;
	}
}
public class TypeCasting {
	public static void main(String[] args) {
		Student s1 = new Student();
		Person p1 = s1;
		String [] a = {"a"};
		System.out.println(p1==s1);
		Student.main(a);
		System.out.println(p1.name);
		System.out.println(s1.name);
		System.out.println("");
		main();
		System.out.println(s1.sid);
	}
	public static void main() {
		System.out.println("Ohyes");
	}
}
