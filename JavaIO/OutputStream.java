

class OutputStream{

	static String stream;
	/*
       Output Streams converts human understandable data into machine understandable data i.e. bytes
       from bytes it can be converted into streams for data transfer or reading as per the requirement

       constructor -> OutputStream() // we cant create any object of OutputStream class coz it is an abstract class, we can only instantiate its inherited classes only.
	   subclasses -> FileOutputStream, ByteArrayOutputStream, FilterOutputStream etc	

       methods -> close()	// clears the buffer memory.
   				  flush()   // flushes the entire buffer memory onto console.
       			  write(-)  //converts byte value into its corresponding char value and stores inside buffer memory of computer
	*/

	private static final String name="Ankit"; // whatever value has been assigned here will always be its only value.


	public static void main(String[] args) throws Exception{
		/*
		for(int i=32; i<=126; i++){
			System.out.write(i);
		}
		System.out.flush();

		

		String ankit="ankit is really cool";
		byte[] byteArr=ankit.getBytes();
		try{
			System.out.write(byteArr);  // System.out/in are called PrintStreams which are basically meant for consoles(testing)
		}catch(Exception e){
			System.out.println(e);
		}finally{
			System.out.close();
		}

		for(int i=0; i<byteArr.length; i++){
			System.out.println(byteArr[i]);
		}
		
		//System.out.flush();  


		
		System.out.println(lent(abc()));
		*/
		/*
		try{
			String name="Abhi";
			//System.out.println(OutputStream.name);
			System.out.println(name);
			if(true){
				throw new Exception("my exception");	
			}
		}catch(Exception e){
			System.out.println("Inside catch block");
			e.getMessage();
		}
		*/
		try{
			abc();
	   	}catch(Exception e){

		}
		

		
		
		String num="5.0";
		Float a=Float.parseFloat(num);
		System.out.println(a+"jigra");
		final String name;
		name="Ankit";
		System.out.println(name);
		int data;
		if((data=10)>14){
			System.out.println("print it");
		}
	}


	public static String abc() throws Exception{
		//try{
		if(true){
			throw new Exception("my created exception");
		}//}catch(Exception e){

		//}
		System.out.println("ankitwa");
		return "ankit";
	}

	public static int lent(String str){
		return str.length();
	}
}