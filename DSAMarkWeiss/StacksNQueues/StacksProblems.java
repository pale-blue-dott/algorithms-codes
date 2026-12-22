import java.util.Stack;

class StacksProblems{
	public static void main(String[] args){
		System.out.println(parenthesesBalancer(")"));
		System.out.println(Math.abs(-10));
	}

	public static boolean parenthesesBalancer(String str){
		String lefty="({[";
		String righty=")}]";
		Stack<Character> stack=new Stack<>();
		for(char c:str.toCharArray()){
			if(lefty.contains(c+"")){
				stack.push(c);
			}else{
					if(righty.contains(c+"")){
						char s=stack.pop();
						if(lefty.indexOf(s)!=righty.indexOf(c)){
							return false;
					}
				}
			}
		}
		if(!lefty.isEmpty()){
			return false;

		}
		return true;
	}

	public static void printN(int n){
		if(n>0){
			System.out.println(n);
			printN(n-1);
		}
	}
}