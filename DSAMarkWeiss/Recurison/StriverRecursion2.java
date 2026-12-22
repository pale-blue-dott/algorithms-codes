import java.util.Arrays;

class StriverRecursion2{
	public static void main(String[] args){
		//System.out.println(summationOfN(100));
		//System.out.println(Arrays.toString(reverseArray(new int[]{1,2,3,4}, 0)));
		System.out.println(palindrome("MADAM", 0));
	}

	public static boolean palindrome(String str, int i){
		if(i >= str.length()-1-i){
			return true;
		}else if(str.charAt(i)!=str.charAt(str.length()-i-1)){
			return false;
		}
		return palindrome(str, i+1);
	}

	public static int[] reverseArray(int[] array, int i){
		if(array.length-1-i <= i){
			return array;
		}
		int temp=array[i];
		array[i]=array[array.length-1-i];
		array[array.length-1-i]=temp;
		return reverseArray(array, i+1);
	}

	public static int summationOfN(int n){
		if(n==1){
			return 1;
		}
		return n+summationOfN(n-1);
	}

}