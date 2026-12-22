import java.util.*;

class StackImpl<T>{
	private List<T> stack;
	private int pointer=0;

	public StackImpl(){
		this.stack=new ArrayList<>();
	}

	public boolean isEmpty(){
		return this.stack.size()==0 || this.stack.get(0)==null;
	}

	public void push(T e){
		if(pointer>=0){
			this.stack.add(e);
			this.pointer+=1;
			//System.out.println("pointer: "+this.pointer);
		}else{
			System.out.println("stacks is underflowing");
			return;
		}
	}

	public T pop(){
		if(pointer>0){
			T elem=this.stack.get(--pointer);
			this.stack.set(pointer, null);
			return elem;
		}else{
			System.out.println("stack is underflowing, add elements");
			pointer=0;
			return null;
		}
	}

	public void peek(){
		if(pointer>=0 && pointer<20){
			//System.out.println(this.stack.get(pointer));
		}
	}

	public String toString(){
		return this.stack.toString();
	}

	public static void main(String[] args){
		
	}



}