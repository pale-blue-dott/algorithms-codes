class ExceptionHandling{
	public static void main(String[] args){
		int a=8;
		int b=0;
		try{
			int c=a/b;   // java creates an exception in this line. 

		}catch(Exception e){     // java uses the catch block to match the exception type created above,
			System.out.println(e.getMessage());   // if exception type is matched, it executes that catch block
			System.out.println("Inside Catch block!!!");
			e.printStackTrace();
		}
		finally{
			System.out.println("Outta Finally block");
			//System.out.println(c);
		}
		System.out.println("Ankitwa");
	}
}