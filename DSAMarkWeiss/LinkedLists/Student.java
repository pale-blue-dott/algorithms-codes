class Human{
	public String name;
	public int age;

	Human(String name, int age){
		this.name=name;
		this.age=age;
	}
	public void name(){
		System.out.println("My name is "+this.name);
	}
}

class Student{
	private Human human;
	private String profession;

	Student(Human human, String profession){
		this.human=human;
		this.profession=profession;
	}

	public static void main(String[] args){
		Human abhi=new Human("ankit", 24);
		Student ankit=new Student(abhi, "Java Dev");
		ankit.human.name();
	}
}