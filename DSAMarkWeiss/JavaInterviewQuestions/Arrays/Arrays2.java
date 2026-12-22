import java.util.Arrays;
import java.util.*;

class Arrays2{

	public static void main(String[] args){
		//System.out.println(Arrays.toString(leftRotateByOnePlace(new int[] {1,2,3,4,5,6})));
		//System.out.println(Arrays.toString(leftRotateByNPlaces(new int[] {1,2,3,4,5,6},6)));
		//System.out.println(Arrays.toString(leftRotateArrByNPlaces2(new int[] {1,2,3,4,5,6},19)));
		//System.out.println(Arrays.toString(moveZeroToEnd(new int[]{0,0,3,4,6,0,0,1})));
		System.out.println(intersectionOfSortedArray(new int[]{4,5,5,5,6,8}, new int[] {5,5,6}));

	}

	public static List<Integer> intersectionOfSortedArray(int[] arr1, int[] arr2){
		List<Integer> list=new ArrayList<>();
		for(int i=0; i<arr1.length; i++){
			int j=0;
			while(j<arr2.length){
				if(arr1[i]==arr2[j]){
					list.add(arr1[i]);
					j++;
					i++;
				}else if(arr1[i]>arr2[j]){
					j++;
				}else{
					break;
				}
			}
		}
		return list;
	}

	private static void swap(int[] arr, int x, int y){
		int temp=arr[x];
		arr[x]=arr[y];
		arr[y]=temp;
	}

	public static int[] moveZeroToEnd(int[] arr){
		int nonzero=-1;
		int zero=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i]!=0){
				swap(arr,++nonzero,i);
			}
		}
		return arr;
	}

	public static int[] leftRotateArrByNPlaces2(int[] arr, int n){
		int m=n%arr.length;
		int[] auxArr=new int[n];
		for(int i=0; i<m; i++){
			auxArr[i]=arr[i];
		}
		for(int i=m; i<arr.length; i++){
			arr[i-m]=arr[i];	
		}
		int j=0;
		for(int i=arr.length-m; i<arr.length; i++){
			arr[i]=auxArr[j++];
		}
		return arr;
		//return sol;
	}

	public static int[] leftRotateArrByNPlaces(int[] arr, int n){
		int rem=n%arr.length;
		int[] sol=leftRotateByNPlaces(arr,rem);
		return sol;
	}

	public static int[] leftRotateByNPlaces(int[] arr, int n){
		int[] auxArr=new int[n];
		for(int i=0; i<n; i++){
			auxArr[i]=arr[i];
		}
		for(int i=n; i<arr.length; i++){
			arr[i-n]=arr[i];	
		}
		int j=0;
		for(int i=arr.length-n; i<arr.length; i++){
			arr[i]=auxArr[j++];
		}
		return arr;
	}

	public static int[] leftRotateByOnePlace(int[] arr){
		int x=arr[0];
		for(int i=1; i<arr.length; i++){
			arr[i-1]=arr[i];
		}
		arr[arr.length-1]=x;
		return arr;
	}

	
}