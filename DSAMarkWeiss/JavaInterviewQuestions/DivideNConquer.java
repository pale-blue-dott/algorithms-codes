import java.util.Arrays;

class DivideNConquer{


	public static void main(String[] args){
		//System.out.println(Arrays.toString(mergeSort(new int[]{6,5,4,3,2,1,9,1}, 0, 7)));
		Class<String> str=String.class;
		str[] names= new String[3];
	}

	public static int[] mergeSort(int[] arr, int p, int q){
		if(p==q){
			return new int[]{arr[p]};
		}
		int mid=(p+q)/2;
		int[] firstHalf=mergeSort(arr, p, mid);
		int[] secHalf=mergeSort(arr, mid+1, q);

		int[] auxArr=new int[firstHalf.length+secHalf.length];
		int i=0; int j=0; int k=0;

		while(i<firstHalf.length && j<secHalf.length){
			if(firstHalf[i]<=secHalf[j]){
				auxArr[k++]=firstHalf[i++];
			}else{
				auxArr[k++]=secHalf[j++];
			}
		}
		while(i<firstHalf.length){
			
			auxArr[k++]=firstHalf[i++];
		}
		while(j<secHalf.length){
			auxArr[k++]=secHalf[j++];
		}
		arr=auxArr;
		return arr;
	}
}
