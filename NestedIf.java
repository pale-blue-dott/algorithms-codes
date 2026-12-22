class NestedIf{

	public static void main(String[] args){

		int age = 21;
		if(age<18)
			System.out.println("Cannot vote!!!");
		else if(age>18 && age<25)
			System.out.println("Can vote but cannot marry");
		else if(age>18 && age<54)
			System.out.println("Can marry but cannot Die");
		else if(age>=54)
			System.out.println("Can die now");

		print();



	}

	static void print(){
		print("Ankit");
	}

	static void print(String str){
		System.out.println("Hello "+ str);
	}



}