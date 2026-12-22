//import java.lang.Objectbag.Bag;
import java.util.Arrays;

class RunningJavaUsingCommandLine<T>{
	public static void main(String[] args){
		/*Bag<Integer> bag=(Bag<Integer>)new Bag[3];
		bag[0]=new Bag<Integer>();
		bag[0].add(80);	*/

		RunningJavaUsingCommandLine<String> name=new RunningJavaUsingCommandLine<>();
		System.out.println(Arrays.toString(name.returnArr()));
	}

	@SuppressWarnings("unchecked")
	public T[] returnArr(){
		T[] name=(T[])new Object[]{"ankit", "kumar"};
		return name;
	} 



}