class A{
	public static void walk(){
		System.out.println("walk");
	}
}

class AB extends A{
	public static void run(){
		System.out.println("run");
	}

	public static void main(String[] args){
		A a=new A();
		((AB) a).run();
	}

	




}

