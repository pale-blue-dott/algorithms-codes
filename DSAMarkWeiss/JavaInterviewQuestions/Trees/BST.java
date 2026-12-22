import java.util.Stack;

class Node{
	int data;
	Node left;
	Node right;

	Node(int data){
		this.data=data;
	}
}

class BST{
	Node root;

	public static void main(String[] args){
		
		/*
		n2.left=n3;
		
		n2.right=n1;
		Node n4=n2.right;  // pointers in java always captures memory address
		System.out.println(n4);
		Stack<String> stack=new Stack<>();
		stack.push("Ankit");
		stack.push(null);
		System.out.println(stack);
		*/

		Node n1=new Node(1);
		Node n2=new Node(2);
		Node n3=new Node(3);
		Node n4=new Node(4);
		Node n5=new Node(5);
		Node n6=new Node(6);
		Node n7=new Node(7);
		Node n8=new Node(8);
		Node n9=new Node(9);

		n1.left=n2; n1.right=n3;
		n2.left=n4; n2.right=n5;
		n5.left=n6; n5.right=n7;
		n3.left=n8; n3.right=n9;

		//iterPreOrder(n1);
		iterInOrder(n1);

	}

	
	public static void iterPreOrder2(Node n){
		Stack<Node> stack= new Stack<>();
		stack.push(n);
		while(!stack.isEmpty()){
			Node node=stack.pop();
			System.out.println(node.data);
			if(node.right!=null){
				stack.push(node.right);
			}if(node.left!=null){
				stack.push(node.left);
			}

		}
	}

	public static void iterPostOrder(){
		
	}

	public static void iterInOrder(Node node){
		Stack<Node> stack=new Stack<>();
		stack.push(node);
		Node temp=node.left;
		while(!stack.isEmpty()){
			if(temp!=null){
				stack.push(temp);
				temp=temp.left;
			}else{
				temp=stack.pop();
				System.out.print(temp.data +"-->");
				temp=temp.right;
			}
			

		}
		if(temp!=null){
			iterInOrder(temp);  //amazingly good job
		}
		
		//System.out.println(stack);
	}

	public static void iterPreOrder(Node node){
		Stack<Node>stack= new Stack<>();
		stack.push(node);
		while(!stack.isEmpty()){
			Node n=stack.pop();
			System.out.println(n.data);
			if(n.right!=null){
				stack.push(n.right);
			}if(n.left!=null){
				stack.push(n.left);
			}
		}
	}

	/*

	public static void insert(Node node,int data){
		
		if(this.root==null){
			this.root=new Node(data);
		}else{
			Node curr=this.root;
			while(curr!=null){
				if(data<curr.data){
					curr=curr.left;

				}else if(curr.data==data){
					System.out.println("Duplicate Item");
					return;
				}else{
					curr=curr.right;
				}
			}
			curr=new Node(data);
			
		}
	}
	*/
}