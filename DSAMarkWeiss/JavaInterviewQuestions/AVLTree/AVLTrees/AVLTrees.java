class Node{
	public int data;
	public Node left;
	public Node right;
	public int height;

	public Node(int val){
		this.data=val;
		this.left=null; this.right=null; this.height=1;
	}
}

class AVLTrees{
	private Node root;



	public static void main(String[] args){
		AVLTrees tree1=new AVLTrees();
		tree1.insert(5);
		tree1.insert(6);
		tree1.insert(7);
		//tree1.insert(8);
		//tree1.insert(9);
		//tree1.insert(10);
	}

	public Node insert(int value){
		Node root=this.root;
		if(this.root==null){
			this.root=new Node(value);
			return this.root;
		}
		return insert(value,root);
		
	}

	private Node insert(int value, Node node){
		if(node==null){
			return new Node(value);
		}else if(value<node.data){
			node.left=insert(value, node.left);
		}else if(value>node.data){
			node.right=insert(value, node.right);
		}
		
		node.height=Math.max(height(node.left), height(node.right))+1;

		Node afterBalancing=node;
		if(checkBF(node)){
			afterBalancing=balanceAvlTree(node, value);
		}
		return afterBalancing;
	}

	private int height(Node node){
		if(node == null){
			return 0;
		}
		return node.height;
	}										 

	private boolean checkBF(Node node){
		int bf=height(node.left) - height(node.right);
		if(bf>1 || bf<-1){
			return true;
		}
		return false;
	}

	private int left(Node node){
		if(node==null){
			return 0;
		}
		return 1+left(node.left);
	}
	private int right(Node node){
		if(node==null){
			return 0;
		}
		return 1+right(node.right);
	}

	private Node balanceAvlTree(Node node, int val){
		Node node1=null;
		if(val<node.left.data){
			 node1=LLRotate(node);
		}else if(val>node.right.data){
			 node1=RRRotate(node);
		}else if(val> node.left.data){
			 node1=LRRotate(node);
		}else{
			 node1=RLRotate(node);
		}
		return node1;
	}

	private Node LLRotate(Node node){
		Node lRST=node.left.right;
		//Node rST=Node.right;
		Node leftST=node.left;
		leftST.right=node;
		node.left=lRST;
		return leftST;
	}

	private Node RRRotate(Node node){
		Node rLST=node.right.left;
		Node rST=node.right;
		rST.left=node;
		node.left=rLST;
		return rST;
	}

	private Node LRRotate(Node node){
		Node lRST=node.left.right;
		lRST.left=node.left;
		lRST.right=node;
		return lRST;
	}

	private Node RLRotate(Node node){
		Node rLST=node.right.left;
		rLST.right=node.left;
		rLST.left=node;
		return rLST;
	}
}

