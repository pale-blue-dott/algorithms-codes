import java.util.Arrays;


class ArrayExamples{
	public static void main(String[] args){
		String[] monthsOfTheYear = {"January", "February", "March",
				"April", "May", "June",
				"July", "August", "September",
				"October", "November", "December" };

		//System.out.println("Months of the year are as follows:");

		// Method III - Using Standard Library Arrays
		//System.out.println(Arrays.toString(monthsOfTheYear));

				//randMonths(monthsOfTheYear);

				//System.out.println(Arrays.toString(monthsOfTheYear));

				int[] array={1,2,35,567,89};

		System.out.println(Arrays.toString(reverse(array, 0, 4)));

	}
	private static void swap(int[] arr, int m , int n){
		int temp=arr[m];
		arr[m]=arr[n];
		arr[n]=temp;
	}

	public static int[] reverse(int[] arr, int start, int end){
		while(start<=end){
			swap(arr, start, end);
			start++;
			end--;
		}
		return arr;
	}

/*
	static void randMonths(String[] arr){
		for(int i=1; i<arr.length; i++){
					swap(arr, i-1, i);

				}
	}


	static void swap(String[] arr, int arr[0]){
		String temp = arr[x];
		arr[x]=arr[y];
		arr[y]=temp;
	}

	*/


}

