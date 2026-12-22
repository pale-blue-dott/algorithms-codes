class NullOrNot{
	private static boolean isNull=true;

	public static int nestedBlock(){
		System.out.println("This is the object oof");
		System.out.println("Nested Block");
		return 80;
	}

	public static int blockOfCode(){
		System.out.println("Ankit");
		int a=nestedBlock();
		System.out.println("Kumar");
		System.out.println("Abhi");
		return a;
	}

	public static void main(String[] args){
		if(!isNull){
			System.out.println("A is Null is false.");
		}
		else if(isNull){
			System.out.println("B is Null is true.");
		}
		System.out.println(blockOfCode());

	}




}