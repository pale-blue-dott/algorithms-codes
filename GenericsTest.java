
import java.io.*;

class GenericsTest<E>{

	public static void main(String[] main){
		int a=65;
		//char b={}a
		System.out.println((char)a);
		char b ='4';
		System.out.println((char)b);

/***
		int a=5;
		int b;
		while((b=run(a))<10){
			System.out.println("Ankit");


		}

***/
		try{

		File f=new File("C://Users//MITHI//OneDrive//Desktop//java totorial//javaInput.txt");

		FileInputStream fis=new FileInputStream(f);
		int i;
		while((i=fis.read())!=-1){
			System.out.println((char)i);
		}


		}catch(IOException e){
			e.getMessage();
		}finally{
		//	fis.close();
		}


	}

	public static int run(int i){
		return ++i;	
	}

}