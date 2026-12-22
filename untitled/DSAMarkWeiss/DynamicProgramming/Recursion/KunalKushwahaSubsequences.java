
import java.util.ArrayList;

class KunalKushwahaSubsequences{
	public static void main(String[] args){
		//System.out.println(skipA("baccad", 0, new StringBuilder()));
		//System.out.println(skipA2("baccad", 0));
		//skipApple("Khwajaappleislob");
		System.out.println(subsets2("abc", ""));
	}
/*
	public static void subsets(String up, String p ){
		if(up.isEmpty()){
			System.out.println(p);
			return ;
		}
		subsets(up.substring(1), p+up.charAt(0));
		subsets(up.substring(1), p);
	}
*/
	public static ArrayList<String> subsets2(String up, String p){
		if(up.isEmpty()){
			ArrayList<String> list=new ArrayList<>(); 
			list.add(p);
			return list;  
		}
		ArrayList<String> left=subsets2(up.substring(1), p);
		ArrayList<String> right=subsets2(up.substring(1), p+up.charAt(0));
		left.addAll(right);
		return left;  // all the subproblem will have the return type of base problem and vice versa.
	}
/*
	public static String skipApple(String str){
		if(str.isEmpty()){
			return "";
		}
		else if(str.subString(0,5)=="apple"){
			return skipApple(str);
		}else{
			return str.chat(0)+skipApple(str.subString(0));
		}
	} */

	public static String skipA2(String str, int i){
		if(i==str.length()){
			return "";
		}else if(str.charAt(i)=='a'){
			return skipA2(str, i+1);
		}else{
			return str.charAt(i)+""+skipA2(str, i+1);
		}
	}

	public static StringBuilder skipA(String str, int i, StringBuilder strB){
		if(i==str.length()){
			return strB;                   // solution of the recusive problem is always of the main problem; solution: "bccd"
		}else if(str.charAt(i)=='a'){
			return skipA(str, i+1, strB);
		}else{
			strB.append(""+str.charAt(i));  // solve the current subproblem
			return skipA(str, i+1, strB);   // transfer the so far solution to its next subproblem; solution:"bccd"
		}

	}
}