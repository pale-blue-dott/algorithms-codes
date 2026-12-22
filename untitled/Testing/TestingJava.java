class Student{

	public void introduce(){
		System.out.println("I am Ankit.");
	}

}

public class TestingJava{
	private Student ankit;

	public static void main(String[] args){
		Student ankit=new Student();
		ankit.introduce();
	}
}