import java.util.*;


class BSTClient{

	public static void main(String[] args){
    	BST bst = new BST();
  
    
    	
		bst.insert(5);
		bst.insert(7);
		bst.insert(6);
		//bst.insert(5);
		bst.insert(4);
		bst.insert(3);
		bst.insert(2);
		bst.insert(1);
		
		
		//System.out.println(bst);
		postOrderIter(bst.getRootNode());
		
		//System.out.println(bst.getRoot());

		//System.out.println(bst.root);
		//System.out.println(bst);

		//inorderIter(bst.getRootNode());
		//inorderIter(bst.getRootNode());
		//preorder(bst.getRootNode());
		//System.out.println();
		//preorderIter(bst.getRootNode());
		//preorderIter(bst.getRootNode());
		//preorderIter(bst.getRootNode());
		//postorder(bst.getRootNode());
	}
/*


	public static void postOrder(BST.Node node) {
    Stack<BST.Node> stack = new Stack<>();
    BST.Node lastVisited = null;

    while (node != null || !stack.isEmpty()) {

        if (node != null) {
            stack.push(node);
            node = node.left;
        }
        else {
            BST.Node temp = stack.peek();

            if (temp.right != null && lastVisited != temp.right) {
                node = temp.right;
            }
            else {
                lastVisited = stack.pop();
                System.out.println(lastVisited);
            }
        }
    }
}
*/

	public static void postOrderIter(BST.Node node){
		Stack <BST.Node> stack=new Stack<>();
		stack.push(node);
		BST.Node lastVisited=null;
		while(!stack.isEmpty()){
			BST.Node temp=stack.peek();
        	if (stack.size() == 1 && lastVisited != null) {  // Special handling for root
            	BST.Node root = stack.peek();
            	if (root.getRightNode() == null || root.getRightNode() == lastVisited) {
					System.out.print(stack.pop() + " ");
                	break;
            }
        }
			while(temp!=null && temp.getLeftNode()!=null && temp.getLeftNode()!=lastVisited){  // if temp.getLeftNode()==lastVisited, last node has already been 
				temp=temp.getLeftNode(); 													   // visited, temp.getLeftNode!=null prevents from pushing null into stack
				stack.push(temp);
			}
			if(temp.hasRightNode() && temp.getRightNode()!=lastVisited){ // if temp has right node and the right node aint last visited, that node has not been traversed
				temp=temp.getRightNode();
				stack.push(temp);
			}else if(temp.getRightNode()==lastVisited || temp.getRightNode()==null){  // current subtree root will be traversed only if lastVisited node was its right node
				lastVisited=stack.pop();                                              // or either its right node is absent
				System.out.print(lastVisited+" ");
				
			}
		}

	}

	public static void postorder(BST.Node node){
	 	if(node==null){
	 		return;
	 	}
	 	postorder(node.getLeftNode());
	 	postorder(node.getRightNode());
	 	System.out.print(node.getNodeData() +"-->");

	 }

	public static void inorderIter(BST.Node node){
		Stack<BST.Node> stack= new Stack<>();
		BST.Node temp=node;
		if(temp!=null){
			stack.push(temp);
		}
		while(!stack.isEmpty()){
			temp=stack.peek();
			if(temp.getLeftNode()!=null){  // if left node of peeked/top node exist, push it inside the stack
				stack.push(temp.getLeftNode());

			}else{                        // if left node does not exist
				while(temp.getRightNode()==null){ // as long as right node of peeked node/temp is also null; while loop stopping from pushing already traversed node
					System.out.print(stack.pop().getNodeData() + "-->");  // pop the peeked node
					if(stack.isEmpty()){
						System.out.println("Traversal Done.");
						return;
					}
					temp=stack.peek();     // peek the stack
				}
				System.out.print(stack.pop().getNodeData() + "-->");  // if right node of peeked node exist
				stack.push(temp.getRightNode());    // push it inside the stack
			}
			
		}
		
	}

	public static void preorderIter(BST.Node node){
		Stack<BST.Node> stack=new Stack<>();
		if(node == null){
			System.out.println("Traversal Done");
			return;
		}
		BST.Node temp=node;
		stack.push(temp);
		while(!stack.isEmpty()){
			temp=stack.peek();
			System.out.print(temp.getNodeData() + "-->");
			if(temp.getLeftNode()!=null){
				stack.push(temp.getLeftNode());
			}else{
				while(temp.getRightNode()==null){ // temp neither has left, nor right subtree.
					stack.pop();                  // remove such nodes
					if(stack.isEmpty()){
						System.out.println("Traversal Done.");
						//System.out.println(stack);
						return;
					}
					temp=stack.peek();
				}
				stack.pop();
				stack.push(temp.getRightNode());
			}
		}

	}

	public static void preorder(BST.Node node){
		if(node!=null){
			System.out.print(node.getNodeData() + "-->");
		}
		if(node.getLeftNode() != null){
			preorder(node.getLeftNode());
		}
		if(node.getRightNode()!=null){
			preorder(node.getRightNode());
		}

	}


	public static BST.Node inorder(BST.Node node){
		if(node.getLeftNode()!=null){
			BST.Node loacalLeft=inorder(node.getLeftNode());
		}
		System.out.print(node.getNodeData() +" ->");
		if(node.getRightNode()!=null){
			BST.Node localRight=inorder(node.getRightNode());
		}
		return node;
	}
/*
	public static void inorderIter(BST.Node node1){
		Stack<BST.Node> stack = new Stack<>();
		stack.push(node1);
		BST.Node node=null;
		
		while(!stack.isEmpty()){
			//BST.Node nextNode=node.getLeftNode();
			//System.out.println(stack);
			
			node = stack.peek();
			if(node!=null){
				stack.push(node.getLeftNode());
			}else{
				stack.pop();
				if(stack.isEmpty()){
					System.out.println("trversal done");
					return;
				}
				BST.Node poppedNode=stack.pop();
				System.out.print(poppedNode.getNodeData()+ " ->");
				stack.push(poppedNode.getRightNode());
			}
		}
		System.out.println(node.getNodeData());
	}
*/

}