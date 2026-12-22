import java.util.Stack;
import java.util.*;


class StackProblems{


	public static void main(String[] args){
		System.out.println(balancedParenthesis("[{}([]{)]"));
		//List<Integer> list=new ArrayList<>();
		//list.add(1);
		//list.set(0, null);
		//System.out.println(list.isEmpty());
		String name="Ankit";
		System.out.println(readMyName(name));


		
	}

	public static String readMyName(String name){
		return name;
	}
	

	public static boolean balancedParenthesis(String expr){
		Stack<Character> stack=new Stack<>();  // make this work as stackimpl class object
		List<Character> lefty=List.of('(','{','[');
		List<Character> righty=List.of(')','}',']');
		//System.out.println(lefty);

		for(int i=0; i<expr.length(); i++){
			char ch=expr.charAt(i);
			if(lefty.contains(ch)){
				stack.push(ch);
				//System.out.println(stack);
			}else if(righty.contains(ch) && (righty.indexOf(ch)!=(lefty.indexOf(stack.pop())))){
				return false;
			}
			//System.out.println("stack: "+stack);
		}
		if(!stack.isEmpty()){
			//System.out.println("+++");
			return false;
		}
		return true;
	}


	
}