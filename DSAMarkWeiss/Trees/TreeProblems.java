class BSTClient{
	public static BST.Node inorderTraversal(BST.Node node){
		if(node.getLeftNode()!=null){
			return inorderTraversal(node.getLeftNode());
		}
		System.out.println(node.getNodeData());
		if(node.getRightNode()!=null){
			return inorderTraversal(node.getRightNode());
		}
		return node;
	}


	public static void main(String[] args){

	}

	public static void inOrder(Node node){
		Stack<Node> stack=new Stack<>();
		if(node==null){
			return;
		}
		stack.push(node);
		while(!stack.isEmpty()){
			Node temp=stack.peek();
			if(temp.left!=null){
				stack.push(temp.left);
			}else{
				temp=stack.pop();
				System.out.println(temp);
				if(temp.right!=null){
					stack.push(temp.right);
				}
			}
		}

	}
}