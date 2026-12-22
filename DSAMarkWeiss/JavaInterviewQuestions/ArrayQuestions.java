
import java.util.Arrays;


class ArrayQuestions{
	public static void main(String[] args){
		//System.out.println(arraySum(new int[]{1,2,3,4}));
		//System.out.println(binarySearch(new int[]{1,2,6,8,10,56,98}, 1));
		//System.out.println(Arrays.toString(rotateByKPosition(new int[]{1,2,3,4,5,6}, 3)));
		//System.out.println(Arrays.toString(largestSumSubArray(new int[] {-1,-5})));
		//System.out.println(Arrays.toString(indexArray2(new int[]{8, -1, 6, 1, 9, 3, 2, 7, 4, -1})));
		//System.out.println(Arrays.toString(sort1ToN(new int[]{8, 5, 6, 1, 9, 3, 2, 7, 4, 10})));
		System.out.println(smallestPosNo(new int[]{8, 5, 6, 1, 9, 11, 2, 7, 4, 10}));

	}

	public static int fastestToPassArray(int[] arr){
		int frogCurrentlyAt=0;
		int rangeOfJump=arr[0];
		int nextJumpSpot=0;
		int noOFJumps=0;
		
		while(frogCurrentlyAt<arr.length){
			nextJumpSpot=frogCurrentlyAt;
			int largest=arr[frogCurrentlyAt];
			int currScan=frogCurrentlyAt;
			while(currScan<rangeOfJump){
				if(arr[currScan]>largest){
					nextJumpSpot=currScan;
					
				}
				currScan++;
			}
			frogCurrentlyAt=frogCurrentlyA+currScan;
			++noOFJumps;
		}
		return noOFJumps;

	}

	public static int smallestPosNo(int[] arr){
		int key=0;
		for(int i=1; i<arr.length+1; i++){
			boolean found=false;
			int j=0;
			while(j<arr.length){
				if(arr[j]==i){
					found=true;
					key=arr[j];
					break;
				}
				j++;
			}
			if(found==false){
				return key+1;
			}

		}
		//System.out.println(":");
		return -1;
	}



	public static int[] sort1ToN(int arr[]){
		for(int i=0; i<arr.length; i++){
			int j=i;
			while(arr[j]!=i+1){
				j++;
			}
			swap(arr, i, j);
		}
		return arr;
	}

	public static int[] indexArray2(int[] arr){
		for(int i=0; i<arr.length; i++){
			//int key=arr[i];
			//int j=i;
			while(i!=arr[i] || arr[i]!=-1){
				System.out.println(Arrays.toString(arr));
				if(arr[i]==-1){
					break;
				}
				swap(arr, i, arr[i]);
			}
		}
		return arr;
	}

	private static int linearSearch(int[] arr, int k){
		for(int i=0; i<arr.length; i++){
			if(arr[i]==k){
				return i;
			}
		}
		return -1;
	}
	private static void swap(int[] arr, int x, int y){
		int temp=arr[x];
		arr[x]=arr[y];
		arr[y]=temp;
	} 

	public static int[] indexArray(int[] arr){
		for(int i=0; i<arr.length; i++){
			int key=linearSearch(arr, i);
			if(key!=-1 && key!=i){
				swap(arr, key, i);
			}
		}
		return arr;

	}

	public static int[] largestSumSubArray(int[] arr){
		int sum=0;
		int start=0;
		int end=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i]+sum>sum){
				sum=arr[i]+sum;
				end=i;
			}else if(sum+arr[i]<0){
				sum=0;
			}
		}
		return new int[]{start,end, sum};
	}



	public static int[] rotateByKPosition(int[] arr, int k){
		int[] auxArr= new int[k];
		for(int i=0; i<auxArr.length; i++){
			auxArr[i]=arr[i];
		}
	
		for(int i=k; i<arr.length; i++){
			arr[i-k]=arr[i];
		}
		int j=0; k=0;
		for(int i=arr.length-k; i<arr.length; i++){
			arr[i]=auxArr[j++];
		}
		return arr;

	}
	

	public static int arraySum(int[] arr){
		int sum=0;
		for(int i=0; i<arr.length; i++){
			sum+=arr[i];
		}
		return sum;
	}
}