import java.util.Objects;

public class BST{
	public Node root;

	public class Node{
		protected int data;
		protected Node left;
		protected Node right;
		protected int height;


		Node(int data){
			this.data=data;
		}

		public int getNodeData(){
			return this.data;
		}

		public Node getLeftNode(){
			return this.left;
		}

		public Node getRightNode(){
			return this.right;
		}

		public boolean hasLeftNode(){
			return this.left!=null;
		}

		public boolean hasRightNode(){
			return this.right!=null;
		}

		public String toString(){
			return this.data+"";
		}

	}

	public Node getRootNode(){
		return this.root;
	}

	public Node insert(int data){
		this.root=insert(this.root, data);
		return this.root;
	}

	private Node insert(Node node, int data){
		if(node==null){
			Node childNode=new Node(data);
			return childNode;
		}
		if(data<node.getNodeData()){
			node.left = insert(node.left, data);
		}
		if(data==node.getNodeData()){
			System.out.println("Node already exists");
			//return node;
		}
		if(data>node.getNodeData()){
			node.right= insert(node.right, data);
			//return node;
		}
		return node;
	
	}

	private Integer printNodeValue(Node node){
		if (node==null){
			return null;
		}
		return node.getNodeData();
	}

	private void iterateTree(Node node){
		System.out.println(printNodeValue(node.getLeftNode())+": <-----" + node.getNodeData() +" -----> :"+ printNodeValue(node.getRightNode()));
		if(!Objects.isNull(node.left)){
			iterateTree(node.getLeftNode());
		}
		if(!Objects.isNull(node.right)){
			iterateTree(node.getRightNode());
		}

		
	}

	public String toString(){
		iterateTree(this.root);
		return null;
	}

	public static void main(String[] args){
		BST bst = new BST();
		
		bst.insert(2);
		bst.insert(4);
		bst.insert(1);
		bst.insert(8);
		bst.insert(3);
		System.out.println(bst.root);
		System.out.println(bst);

	}
}



