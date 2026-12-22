import java.util.Optional;
import java.util.Arrays;
import java.util.function.Supplier;
import java.util.List;
import java.lang.Class;

class Riyu{
	public static String name="ankit";

	public static String getname(String naam){
		return naam;
	}

	public static void makeArr(){
		String[] strArr={"ankit", "kumar", "abhi"};
	}

	

	public static void main(String[] args) throws Exception{
		String nae=getname(name);//.orElseThrow(()->new Exception("Something Happened"));
		System.out.println(getname(nae));
		Object obj = new String[]{"ankit", "kumar", "abhi"};
		//String[] strObj=obj;
		//obj.toString();

		//SSupplier<List<String>> suppList= (ankit)->{ankit.add("ankit");System.out.println(ankit.getClass());};

		//System.out.println(Arrays.toString(strArr));
		try{
			printName("ankit");
		}catch(Exception e){
			e.printStackTrace();
		}
		
		System.out.println("Ankit".compareTo("ankit"));
		System.out.println((byte)'A');
		//String name="ankit";
		//Class<?> myClass=Class.forName("Riyu");
		//Methods m=myClass.getMethods()[0];
		//System.out.println(Arrays.toString(commonElements(new int[]{1,2,3}, new int[]{3})));
		final String name="ankit";
		//name="ankit";
		System.out.println(name);

	}


	public static int[] commonElements(int[] arr1, int[] arr2){
		int i=0; int j=0;
		int[] sArr; int[] lArr; int[] newArr;
		if(arr1.length>arr2.length){
			newArr=new int[arr2.length];
			newArr=arr2;
			sArr=arr1;
			lArr=arr2;
		}else{
			newArr=new int[arr1.length];
			newArr=arr1;
			sArr=arr2;
			lArr=arr1;
		}
		while(i<sArr.length){
			
			while(sArr[i]>lArr[j]){
				j++;
			}
			if(sArr[i]==lArr[j]){
				newArr[i]=sArr[j];
				i++; j++;
			}
			i++;
		}
		return newArr;

		
	}

	public static String printName(String name) throws Exception{
		//if(true)
		//	throw new RuntimeException("exception is thrown");
		return name;
	}
}

