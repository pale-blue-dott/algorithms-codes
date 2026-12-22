import java.io.File;

class InputStream{
	public static void main(String[] args){
		/**

		File file=new File("ankit");
		//File file=new File("C:\\Users\\MITHI\\OneDrive");
		String currDir=System.getProperty("user.dir");
		System.out.println(currDir);

		//System.out.println(file);

		byte a=10;
		System.out.println((char)a);

		***/

		try{
			System.out.println(8/0);
		}catch(ArithmeticException e){
			System.out.println("inside catch!!!");

			e.getMessage();
		}
		System.out.println("ankit");
		
	}
}