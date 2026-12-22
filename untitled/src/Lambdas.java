interface ABC{
	public void print();
}

public class Lambdas{
	/*
	public static String printAbc(ABC abc){

		System.out.println("Ankit");
		return abc.print()+"Shikhar";
	}
	*/

	public static void main(String[] args){
		ABC ld=new ABC(){
			public void print(){
				System.out.println("ankit");
			}
		};
		ld.print();
		System.out.println("id: "+ld.getClass());


		ABC xyz=()->System.out.println("Ankit KR ABHI");
		xyz.print();
		System.out.println(xyz.getClass());
	}
}