import java.util.*;

public class Arrays2{
	public static void main(String[] args){
		//System.out.println(Arrays.toString());
		//System.out.println("Ankit KR");
		//System.out.println(Arrays.toString(leftRotateBy1(new int[]{1,2,3,4,5,6,7})));
		//System.out.println(Arrays.toString(leftRortateByN(9, new int[]{1,2,3,4,5,6,7,8,9})));
		//System.out.println(Arrays.toString(moveZeroesToEnd(new int[] {0,0,1,0,2,0,3,0,0,8,5,0})));
		//System.out.println(linearSearch(6,new int[]{1,2,3,4,5,6,7}));
		unionOfArrays(new int[]{1,2,3,4,5}, new int[]{5,6,7,8});

	}
	public static ArrayList<Integer> unionOfArrays(int[] a, int[] b){
		ArrayList<Integer> solution=new ArrayList<>(); 
		int n=Math.min(a.length, b.length);
		for(int i=0; i<n; i++){
			if(a.lenth=)
		}
		return solution;


	}
	
	public static int linearSearch(int k, int[] arr){
		for(int i=0; i<arr.length; i++){
			if(arr[i]==k){
				return i;
			}
		}
		return -1;
	}

	public static int[] moveZeroesToEnd(int[] arr){
		int j=-1;
		for(int i=0; i<arr.length; i++){
			if(arr[i]!=0){
				swap(arr,++j,i);
			}
		}
		return arr;
	}
	
	public static void swap(int[] arr, int j, int k){
		int temp=arr[k];
		arr[k]=arr[j];
		arr[j]=temp;
	}

	public static int[] leftRortateByN(int x,int[] arr){
		int n=x%arr.length;
		int[] temp= new int[n];
		for(int i=0; i<n; i++){
			temp[i]=arr[i];
		}

		int j=0;
		for(int i=n; i<arr.length; i++){
			arr[j++]=arr[i];
		}

		int k=0;
		while(j<arr.length){
			arr[j++]=temp[k++];
		}
		return arr;
	}

	public static int[] leftRotateBy1(int[] arr){
		int saved=arr[0];
		for(int i=1; i<arr.length; i++){
			arr[i=1]=arr[i];
		}
		arr[arr.length-1]=saved;
		return arr;
	}
}