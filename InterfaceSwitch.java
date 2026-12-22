interface Shape{
	Shape draw();
}

class Triangle implements Shape{
	public Shape draw(){
		Shape shape = new Triangle();
		return shape;
	}
}

class Circle implements Shape{
	public Shape draw(){
		Shape shape = new Circle();
		return shape;
	}
}

public class InterfaceSwitch{
	public static void main(String[] args){
		//Shape s=new Triangle();
		//Shape shape1=s.draw();
		//Shape shape2=(Circle)s;
		//System.out.println(shape2.draw());
		System.out.println("Ankit kr");
	}
} 