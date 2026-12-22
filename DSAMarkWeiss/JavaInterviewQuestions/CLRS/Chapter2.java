import java.util.Arrays;

class Chapter2{

	public static void main(String[] args){
		//System.out.println(Arrays.toString(insertionSort(new int[] {4,3,2,1})));
		//System.out.println(arraySum(new int[] {4,3,2,1}));
		System.out.println(linearSearch(new int[] {4,3,2,1}, 90));
	
	}

	public static int linearSearch(int[] arr, int x){
		int ans=Integer.MIN_VALUE;

		for(int i=0; i<arr.length; i++){
			if(arr[i]==x){
				return i;
			}
		}
		return ans;
	}

	public static int arraySum(int[] arr){
		int sum=0;
		for(int i=0; i<arr.length; i++){
			sum+=arr[i];

		}
		return sum;
	}

	public static int[] insertionSort(int[] arr){
		for(int i=1; i<arr.length; i++){
			int key=arr[i];
			int j=i-1;
			while(j>=0 && key<arr[j]){
				arr[j+1]=arr[j];
				j--;
			}
			arr[++j]=key;
			
		}
		return arr;
	}


}