import java.util.Arrays;

class Array2{
	public static void main(String[] args){
		//System.out.println(Arrays.toString(leftRotateByOne(new int[]{1,2,3,4,5,6})));
		System.out.println(Arrays.toString(leftRotateByNPlaces(new int[]{1,2,3,4,5,6}, 9)));
		System.out.println(Arrays.toString(moveZeroesToEnd(new int[]{0,0,1,2,3,0,4,5,0,6,0})));

	}

	public static int[] moveZeroesToEnd(int[] arr){
		// swap the least zeroth value with first non-zeroth value that comes after zeroth value  
		int zero=-1;
		for(int i=0; i<arr.length; i++){
			if(arr[i]==0){
				zero=i;
				break;
			}
		}
		if(zero==-1){
			return arr;
		}else{
			for(int j=zero+1; j<arr.length; j++){
				if(arr[j]!=0){
					int temp=arr[j];
					arr[j]=arr[zero];
					arr[zero]=temp;
					zero++;
				}
			}
		}
		return arr;
	}

	public static int[] leftRotateByOne(int[] arr){
		int curr=arr[0];
		for(int i=1; i<arr.length; i++){
			arr[i-1]=arr[i];
		}
		arr[arr.length-1]=curr;
		return arr;
	}

	public static int[] leftRotateByNPlaces(int[] arr, int n){
		reverseArr(0,(n-1)%arr.length, arr);
		reverseArr(n,arr.length-1,arr);
		reverseArr(0,arr.length-1, arr);
		return arr;
	}

	private static void reverseArr(int x, int y, int[] arr){
		int temp=0;
		while(x<y){
			temp=arr[x];
			arr[x]=arr[y];
			arr[y]=temp;
			x++;
			y--;
			//System.out.println(Arrays.toString(arr));
		}
	}
	
}