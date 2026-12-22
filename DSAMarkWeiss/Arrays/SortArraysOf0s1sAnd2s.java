
import java.util.Arrays;

class SortArraysOf0s1s2s{
	public static void main(String[] args){
		System.out.println(Arrays.toString(sort0s1s2s(new int[]{2,2,1,1,0})));

	}

	public static int[] sort0s1s2s(int[] arr){
		for(int i=0; i<arr.length-1; i++){
			for(int j=i+1; j<arr.length; j++){
				if(arr[j]<arr[i]){
					int temp=arr[j];
					arr[j]=arr[i];
					arr[i]=temp;
				}
			}
		}
		return arr;
	}
}