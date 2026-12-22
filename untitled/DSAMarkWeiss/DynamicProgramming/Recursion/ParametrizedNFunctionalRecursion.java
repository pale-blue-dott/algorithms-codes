import java.util.Arrays;

class ParametrizedNFunctionalRecursion{

	public static void main(String[] args){
		//System.out.println(summationOfN(0,7,0));
		//System.out.println(factorialOfN(7));
		//System.out.println(Arrays.toString(reverseAnArray(new int[]{1,2,3,4,5}, 0, 4)));
		System.out.println(isPalindrome("naman", 0, 4));
	}

	public static boolean isPalindrome(String s, int i, int j){
		if(i<j && s.charAt(i)!=(s.charAt(j))){
			return false;
		}else if(i>=j){
			return true;
		}
		return isPalindrome(s, i+1, j-1);
	}

	public static int[] reverseAnArray(int[] arr, int i, int j){
		if(i>=j){
			return arr; // as soon as memory stack of a recursive function gets emptied,
		}               // the most immediate value the recursive function gives is returned in the main method.
		int temp=arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
		return reverseAnArray(arr, i+1, j-1);
	}

	public static int factorialOfN(int n){
		if(n==0){
			return 1;
		}
		return n*factorialOfN(n-1);
	}

	public static int summationOfN(int m, int n, int sum){
		if(m==n){         // we can never instantiate variables inside method body.
			sum+=n;       // but we can update the variable inside method-body of recursive problems
			return sum;
		}
		sum+=m;
		return summationOfN(m+1,n,sum); // we can store the updated value inside parameter of its subproblem as well.

		
	}

}