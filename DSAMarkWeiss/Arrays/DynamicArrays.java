import java.util.Arrays;

class DynamicArrays{
	private int[] array=new int[8];
	private static int current=-1;

	private int insert(int element){
		if(current>=this.array.length*0.75){
			int[] newArray=resize(this.array);
			this.array=newArray;
		}
		array[++current]=element;
		return element;
	
	}

	private int[] resize(int[] arr){
		int newCap=2*arr.length;
		int[] newArr=new int[newCap];
		for(int i=0; i<arr.length; i++){
			newArr[i]=arr[i];
		}
		return newArr;
	}


	public String toString(){
		return Arrays.toString(this.array);
	}

	public static void main(String[] args){
		DynamicArrays da=new DynamicArrays();
		for(int i=0; i<100; i++){
			da.insert(i);
		}
		System.out.println(da);
	}

	

	
}