import java.util.ArrayList;
import java.util.List;

class AllKindOfRecursionPattern{

	public static void main(String[] args){
		//System.out.println(subsequenceWhoseSumIsk(new int[]{1,2,3,4}, 10, 0, new ArrayList<>()));
		//System.out.println(printAllSubsequence(new int[]{1,2}, 0, new ArrayList<>()));

		/* ArrayList<Integer> list=new ArrayList<>();
		ArrayList<Integer> list2= new ArrayList<>();
		list.add(0);
		list2.add(1);
		list2.add(2);
		list2.add(3);
		list2.add(4);
		list.add(180);
		list.addAll(list2);
		//System.out.println(list);
		ArrayList<ArrayList<Integer>> list3=new ArrayList<>();
		list3.add(list);
		list3.add(list2);
		System.out.println(list3); */
		int[][] arr= new int[][]{{1,2,3},{4,5,6}, {7,8,9}};
		System.out.println(Integer.MIN_VALUE);
		System.out.println(Integer.MAX_VALUE);
		System.out.println(Float.MIN_VALUE);
	}

/*
	public static ArrayList<Integer> printAllSubset(inr[] arr, int i, ArrayList<Integer> list){
		if(i==arr.length){
			ArrayList<Integer> temp=new ArrayList<Integer>();
			temp.add(list.size()-1);
			return temp; 
		}
  		
  		ArrayList<Integer> left=printAllSubset(arr, i+1, list);  
		ArrayList<Integer> right=printAllSubset(arr, i+1, list.add(arr[i]));
	} 

	*/

/*
	public static ArrayList<ArrayList> subsequenceWhoseSumIsk(int[] arr, int  k, int i, ArrayList<Integer> list){
		if(i==arr.length){
			int sum=0;
			for(int j=0; j<list.size(); j++){
				sum+=list.get(i);
			}
			if(sum==k){
				ArrayList<ArrayList> solution=new ArrayList<>();
				solution.add(list);
				return solution;
			}
			return null;
		}
		list.add(arr[i]);
		ArrayList<ArrayList> left=subsequenceWhoseSumIsk(arr, k, i+1, list);
		list.remove(arr[i]);
		ArrayList<ArrayList> right=subsequenceWhoseSumIsk(arr, k, i+1, list);
		left.addAll(right);
		return left;
	}

	public static ArrayList<ArrayList<Integer>> printAllSubsequence(int[] arr, int i, ArrayList<Integer>list){
		if(i==arr.length){
			ArrayList<ArrayList<Integer>> list2=new ArrayList<ArrayList<Integer>>();
			list2.add(list);   // this is the first time, any Integer datatype is added into the list.
			return list2;

		}
		ArrayList<ArrayList<Integer>> left=printAllSubsequence(arr, i+1, list);   // all the subproblem's solution will be added into
		list.addAll(List.of(arr[i]));
		ArrayList<ArrayList<Integer>> right=printAllSubsequence(arr, i+1, list);  // the list after base case's solution will be added.
		left.addAll(right);
		return left;

	}

	*/

	



}