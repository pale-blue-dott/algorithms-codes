class AVLTree{
	private Node root;



	public static void main(String[] args){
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
		//iterInOrder(n1);
		
	}

	private int height(Node node){
		if(node.left==null || node.right==null){
			return 0;
		}else{
			node.height=Math.max(height(node.left), height(node.right))+1;
			return node.height;
		}

		
	}

	private int balanceFactor(Node node){
		int bf=height(n.left)-height(n.right);
		return bf;
	} 

	public Node insert(int n){
		if(this.root==null){
			this.root=insert(n, null);
			return this.root;
		}
		this.root=insert(n,this.root);

	
	} 

	private Node leftRight(Node node){
		Node nodeRight=node.right;
		Node nodeLeft=node.left;
		Node nodeLeftRight=nodeLeft.right;
		nodeLeftRight.left=nodeLeft;
		nodeLeftRight.right=
		return nodeLeftRight;
	}

	public Node leftLeft(Node node){
		Node lefty=node.left;
		leftt.left=node;
		return lefty;
	}

	private Node insert(int data, Node node){
		if(node==null){
			return new Node(data);
		}
		if(data<node.data){
			node.left=insert(data, node.left)
		}else{
			node.right=insert(data, node.right);
		}
		if(balanceFactor(node)>1 || balanceFactor(node)<-1){
			if(data<node.left.data){
				leftLeft(node);
			}else if(data>node.left.data){
				leftRight(node);
			}else if(data<node.right.data){
				rightLeft(node);
			}else{
				leftRight(node);
			}
		}
		
	}
}