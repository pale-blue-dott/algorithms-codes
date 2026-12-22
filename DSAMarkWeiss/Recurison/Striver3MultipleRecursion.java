import java.util.*;
import java.util.Arrays;

class Striver3MultipleRecursion{
	public static void main(String[] args){
		//System.out.println(fib(12));
		//System.out.println(subsequence("ankit", 0, new ArrayList<>()));
		//System.out.println(skipA("ankita", 0, 4));
		//System.out.println(skipStr("ankitnaan", "an"));
		//printSubseq("", "abc");
		//System.out.println(printSubseq2("", "abc"));
		int[] arr = new int[] {1, 2, 3};

		//subArray(arr, new ArrayList<>(), 0, 3);
		//System.out.println(subArray2(arr, new ArrayList<>(), 0, 6));
		//System.out.println(subArrayCount(arr, new ArrayList<>(), 0, 6));
		//System.out.println(" ".substring(1).substring(1));
		//System.out.println(combinatorialSum(arr, new ArrayList<>(), 0, 5));
		//List<Integer> list=new ArrayList<>();
		//list.add(1); list.add(2);
		//List<Integer> list2=new ArrayList<>();
		//list.add(3); list.add(4);
		//list.addAll(list2);
		//System.out.println(list);
		//List<Integer> copiedList = List.copyOf(list);
		//System.out.println(copiedList);
		//System.out.println(listSum(copedList));
		//System.out.println(evenRecursive(6));
		//System.out.println(Print(15));
		//System.out.println(isArraySorted(new int[]{1,2,3,4,5,6,0}, 0));
		//permutation(arr, new ArrayList<>(), new boolean[]{false, false, false}, 0);
		///stringPermutation("abc", "", new boolean[]{false, false, false}, 0);
		//System.out.println(method(2,3));
	
	}

	

	public static void stringPermutation(String str, String str2, boolean[] set, int i){
		if(str2.length()==str.length()){
			System.out.println(str2);
			return;
		}
		for(int j=0; j<str.length(); j++){
			char ch=str.charAt(j);
			if(!set[j]){
				str2=str2+ch;
				set[j]=true;
				stringPermutation(str, str2, set, i+1);
				set[j]=false;
				str2=str2.substring(0,str2.length()-1);
			}
			
		}

	}
	

	public static void permutation(int[] arr, List<Integer> list, boolean[] set, int i){
		if(list.size()==arr.length){
			System.out.println(list);
			return;
		}
		for(int j=0; j<arr.length; j++){
			int elem=arr[j];
			if(!set[j]){
				list.add(elem);
				set[j]=true;
				permutation(arr, list, set, i+1);
				list.remove(list.size()-1);
				set[j]=false;

			}
			
		}

	}

	public static boolean isArraySorted(int[] arr, int i){
		if(i==arr.length-1){
			return true;
		}
		if(arr[i]>arr[i+1]){
			return false;
		}
		return isArraySorted(arr, i+1);
	}

	 public static int Print(int n) { 
 		if( n == 0) // this is the terminating base case 
            return 0; 
 		else {  //System.out.println(n); 
 			return Print(n-1) ; // recursive call to itself again 
        } 
    }
    

	public static int evenRecursive(int n){
		if(n==0){
			return 0;
		}
		
		if(n%2==0){
			 return n+evenRecursive(n-1);
			
		}
		return evenRecursive(n-1);
	}

	private static int listSum(List<Integer> list){
		int sum=0;
		for(int i: list){
			sum+=i;
		}
		return sum;
	}

	public static List<List<Integer>> combinatorialSum(
        int[] arr, List<Integer> list, int i, int sum) {

    List<List<Integer>> list5 = new ArrayList<>();
    int sumOfList = listSum(list);

    if (sumOfList == sum) {
        List<Integer> copiedList = new ArrayList<>(list);
        list5.add(copiedList);
        return list5;
    }

    if (i == arr.length || sumOfList > sum) {
        return list5;
    }

    if (sumOfList < sum) {
        List<List<Integer>> list2 = new ArrayList<>();

        if (arr[i] > 0) {
            list.add(arr[i]);
            list2 = combinatorialSum(arr, list, i, sum);
            list.remove(list.size() - 1);
        }

        list.add(arr[i]);
        List<List<Integer>> list3 =
                combinatorialSum(arr, list, i + 1, sum);
        list.remove(list.size() - 1);

       // List<List<Integer>> list4 =
       //         combinatorialSum(arr, list, i + 1, sum);

        //list3.addAll(list4);
        list3.addAll(list2);
        list5.addAll(list3);
    }

    return list5;
}

	
	/*
	public static List<List<Integer>> combinatorialSum(int[] arr, List<Integer> list, int i, int sum){
		List<List<Integer>> gList= new ArrayList<>();
		if(sum==0){
			gList.add(list);
			return gList;
		}

		if(i==arr.length){
			if(sum==0){
				List<Integer> localList=List.copyOf(list);
				gList.add(localList);
			}
			return gList;
		}
		System.out.println(gList);
		if(arr[i]!=0){
			list.add(arr[i]);
			List<List<Integer>> list1=combinatorialSum(arr, list, i, sum-arr[i]);
			list.remove(list.size()-1);
		}
		
		list.add(arr[i]);
		List<List<Integer>> list2=combinatorialSum(arr, list, i+1, sum-arr[i]);
		list.remove(list.size()-1);
		List<List<Integer>> list3=combinatorialSum(arr, list, i+1, sum-arr[i]);


		return gList;
	}
	


	public static List<List<Integer>> combinatorialSum(int[] arr, List<Integer> list, int i, int sum){  // needs fixing
		List<List<Integer>> list5=new ArrayList<>();
		int sumOfList=listSum(list);
		if(sumOfList==sum){
			List<List<Integer>> localList=new ArrayList<>();
			List<Integer> copiedList=List.copyOf(list);
			localList.add(copiedList);
			return localList;
		}

		if(i==arr.length){  // base case
			List<List<Integer>> localList=new ArrayList<>();
			if(sumOfList==sum){
				List<Integer> copiedList=List.copyOf(list);
				//list5.add(copiedList);
				localList.add(copiedList);
			}
			return localList;
		}

		if(sumOfList<sum){
			List<List<Integer>> list2=null;
			if(arr[i]!=0){
				list.add(arr[i]);
				list2=combinatorialSum(arr, list, i, sum );
				list.remove(list.size()-1);
			}
			list.add(arr[i]);
			List<List<Integer>> list3=combinatorialSum(arr, list, i+1, sum);
			list.remove(list.size()-1);
			List<List<Integer>> list4=combinatorialSum(arr, list, i+1, sum);
			list3.addAll(list4);
			list3.addAll(list2);
			list5.addAll(list3);
		}
		return list5;
	}

	*/

	public static int subArrayCount(int[] arr, List<Integer> list, int i, int k){
		//int count=0;
		if(i==arr.length){
			int sum=0;
			for(int j:list){
				sum+=j;
			}
			if(sum==k){
				return 1;
			}
			return 0;
		}
		list.add(arr[i]);
		//System.out.println(list);
		int left=/*count*/subArrayCount(arr, list, i+1, k);
	    
		list.remove(list.size()-1);
		//System.out.println(list);
		int right= /*count*/subArrayCount(arr, list, i+1, k);
		//System.out.println("No such subarray exist");
		return left+right;
	}

	public static List<Integer> subArray2(int[] arr, List<Integer> list, int i, int k){
		if(i==arr.length){
			return list;
		}
		list.add(arr[i]);
		//System.out.println(list);
		List<Integer> list1=subArray2(arr, list, i+1, k);
	    int sum=0;
		for(int j:list1){
			sum+=j;
		}
		if(sum==k){
			return list1;
		}
		list.remove(list.size()-1);
		//System.out.println(list);
		List<Integer> list2= subArray2(arr, list, i+1, k);
		sum=0;
		for(int j:list2){
			sum+=j;
		}
		if(sum==k){
			return list2;
		}
		//System.out.println("No such subarray exist");
		return list;
	}


	public static void subArray(int[] arr, List<Integer> list, int i, int k){
		if(i==arr.length){
			int sum=0;
			for(int j:list){
				sum+=j;
			}
			if(sum==k){
				System.out.println(list);
			}
			return;
		}
		list.add(arr[i]);
		//System.out.println(list);
		subArray(arr, list, i+1, 3);
		
		list.remove(list.size()-1);
		//System.out.println(list);
		subArray(arr, list, i+1, 3);
		
	}

	public static List<String> printSubseq2(String sub, String str){
		if(str.length()==0){
			List<String> list = new ArrayList<>(0);
			list.add(sub);
			return list;
		}
		List<String> list1=printSubseq2(sub+str.substring(0,1), str.substring(1));
		List<String> list2=printSubseq2(sub+str.substring(0,0), str.substring(1));
		list1.addAll(list2);
		return list1;
	}

	public static void printSubseq(String sub, String str){
		if(str.length()==0){
			System.out.println(sub);
			return;
		}
		printSubseq(sub+str.substring(0,1), str.substring(1));
		printSubseq(sub+str.substring(0,0), str.substring(1));
	}

	public static String skipStr(String str, String sub){
		if(str.length()<sub.length()){
			return str;
		}
		if(str.substring(0,sub.length()).equals(sub)){
			return ""+skipStr(str.substring(sub.length()), sub);
		}
		return str.charAt(0)+skipStr(str.substring(1), sub);

	}

	public static String skipA(String str, int i, int j){
		
		if(i==j){
			char ch=str.charAt(i);
			if(ch=='a'){
				return "";
			}
			return ch+"";
		}
		int mid=(i+j)/2;
		return skipA(str, i, mid) + skipA(str, mid+1, j);
	} 

	public static int fib(int n){
		if(n<2){
			return n;
		}
		return fib(n-1)+fib(n-2);
	}

	public static List<String> subsequence(String str, int i, List<String> list){
		if(i==str.length()){
			return list;
		}
		String first=str.substring(0,i)+str.substring(i+1);
		String second=str.substring(0);
		list.add(first);
		list.add(second);
		subsequence(first, i+1, list);
		subsequence(second, i+1, list);
		return list;

	}
}