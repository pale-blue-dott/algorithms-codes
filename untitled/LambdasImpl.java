import java.util.Arrays;
import java.util.Scanner;

class LambdasImpl{


	public static void main(String[] args){
		/*
		Lambdas l= x-> x.length();

		System.out.println(l.add("ankit"));
		try{
			int x = 10, y = 0, z = 0;
			z = x / y;
			System.out.println(x);
			System.out.println(5/0);
			System.out.println("sunnnananana");

		}
		
		catch(ArithmeticException f){
			f.printStackTrace();
		}
		finally{
			System.out.println("executing finally block");
		}
		System.out.println("ankit");
		System.out.println("kumar");
		System.out.println("abhi");
		

		Scanner keyboard=new Scanner(System.in);
		boolean validInput=false;
		while(!validInput){
			try{
				System.out.print("Enter an int :");
				int input=keyboard.nextInt();
				validInput=true;

			}catch(Exception e){
				validInput=false;
			}

		}
		System.out.println("Valid Input Finally...!");
		*/
			method1(); // throws exception; if compiler throws exception by itself control flow of the prgram breaks
			method2(); // when exception is handled by user, control flow dows not breaks.
		
		
		

	}
		

		public static int method1() throws ArithmeticException{
			try{
				int a=8;
				int b=0;
				return a/b;	
			
			}catch(ArithmeticException e){
				e.printStackTrace();
			}
			return 0;

		}

		public static void method2(){

			System.out.println("Method2 executed here");
		}
	
}