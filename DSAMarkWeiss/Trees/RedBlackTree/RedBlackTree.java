class RedBlackTree{
	private Node sentinel=new Node(0, false, null, null);
	private Node root;


	private class Node{
		private Node left;
		private Node right;
		private Node parent;
		private int data;
		private boolean color;


		private Node(int data){
			this.data=data;
			this.color=true; // true == red
			this.left=RedBlackTree.this.sentinel;
			this.right=RedBlackTree.this.sentinel;


		}

		private Node(int data, boolean color, Node left, Node right){
			this(data);
			this.color=color;
			this.left=left;
			this.right=right;
		}

		public boolean getColor(){
			return this.color;
		}

		public void setColor(boolean binary){
			this.color=binary;
		}

		public int getData(){
			return this.data;
		}

		public Node getLeft(){
			return this.left;
		}

		public Node getRight(){
			return this.right;
		}

		public Node getParent(){
			return this.parent;
		}


		public void setLeft(Node node){
			this.left=node;
			if(node!=sentinel){
				node.parent=this;
			}
		}

		public void setRight(Node node){
			this.right=node;
			if(node!=sentinel){
				node.parent=this;
			}
		}

		public void setParent(Node node){
			this.parent=node;
		}

		public String toString(){
			return this.getData() + "";
		}

	}


	public Node getRoot(){
		return this.root;
	}

	public void switchColor(Node node){
		if(node!=this.sentinel){
			node.color=!node.color;
		}

	}

	public Node getSibling(Node node){
		Node temp=node.getParent();
		Node sibling;
		if(temp.getLeft() == node){
			sibling=temp.getRight();
		}else{
			sibling=temp.getLeft();
		}
		return sibling;	
	}

	public String toString(){
		return toString(this.getRoot());
	}

	
    public String toString(Node node){
    	String s;
    	if(node.getLeft()!=sentinel){
    		s=node.getLeft().getColor()?"Red":"Black";
    		System.out.print(node.getLeft() +"("+ s +")");
    	}else{
    		System.out.print("sentinel");
    	}
    	s=node.getColor()?"Red":"Black";
    	System.out.print("<------"+node.getData()+"("+ s +")" +"------>");
    	if(node.getRight()!=sentinel){
    		s=node.getRight().getColor()?"Red":"Black";
    		System.out.print(node.getRight() + "("+ s +")");
    	}else{
    		System.out.print("sentinel");
    	}
    	System.out.println();
    	if(node.getLeft()!=sentinel){
    		toString(node.getLeft());
    	}
    	if(node.getRight()!=sentinel){
    		toString(node.getRight());
    	}
    	return "";
    }


	public void createParentChildLink(Node child, Node father){
		if(child.getParent()!=father){
			System.out.println("No father-child relation exists between nodes " + father.getData() + " and " + child.getData());
			return;
		}
		if(father.getLeft()==child){
			father.setLeft(child);		
		}else{
			father.setRight(child);
		}
	}

	public Node search(int data){
		Node current=this.root;
		while(true){
			if(current==this.sentinel){
				System.out.println("Data doesnt exist in bst structure*");
				return null;
			}else if(current.getData()<data){
				current=current.getRight();
			}else if(current.getData()>data){
				current=current.getLeft();
			}else{
				System.out.println("Input value is available");	
				return current;
			}
		}
	}

	public static void main(String[] args){
		RedBlackTree bst=new RedBlackTree();
		//System.out.println(bst.sentinel.getColor());
		bst.insert(10); 
		//bst.insert(8);
		//bst.insert(9);
		//bst.insert(13);
		//bst.insert(14);
		
		bst.insert(18);
		bst.insert(7);
		bst.insert(15);
		bst.insert(16);
		bst.insert(30);
		bst.insert(25);
		bst.insert(40);
		bst.insert(60);
		bst.insert(2);
		bst.insert(1);
		bst.insert(70);
		//bst.insert(); 
		bst.search(18); 
		System.out.println(bst);
	}

	public void insert(int data){
		if (this.root == null) {
        	this.root = new Node(data);
        	switchColor(this.root);
        	return;
    	}

    	Node current = this.root;

    	while (true) {
    		//System.out.println(current+ " is inserted");
        	if (data == current.getData()) {
            	System.out.println("Data already exists in the tree");
            	return;
        	}

        	if (data < current.getData()) {
            	if (current.getLeft() == sentinel) {
                	current.setLeft(new Node(data));
                	current=current.getLeft();
                	break;
            	}

            	current = current.getLeft();

        	} else {
            	if (current.getRight() == sentinel) {
                	current.setRight(new Node(data));
                	current=current.getRight();
                	break;
            	}

            	current = current.getRight();
        	}

    	} 
		Node parent=current.getParent(); // 
		while(parent!=null && parent.getColor() == current.getColor() && current.getColor()){
			Node sibling=this.getSibling(parent);
			//System.out.println("sibling of " + parent+ "is"+ sibling);
			Node grandparent=parent.getParent();
			if(sibling.getColor() == parent.getColor()){
				switchColor(parent);
				switchColor(sibling);
				if(grandparent!=this.root){
					switchColor(grandparent);
				}
				current=grandparent;	
			}else{
				Node util;
				switchColor(grandparent);
				if(parent.getData()>grandparent.getData()){
					if(parent.getData()>current.getData()){
						switchColor(current);
						util=RLCondition(parent);
					}else{
						switchColor(parent);
						util=RRCondition(parent);
					}
				}else{
					if(parent.getData()>current.getData()){
						switchColor(parent);
						util=LLCondition(parent);
					}else{
						switchColor(current);
						util=LRCondition(parent);
					}
				}
				
				current=util;
			}
			this.root.setColor(false);
			//this.root.setParent(null);	
			parent=current.getParent();
		}
	}

	public Node LLCondition(Node node){
		Node rChild=node.getRight();
		Node grandfather=node.getParent();
		Node greatGrandfather=null;
		if(grandfather!=this.root){
			greatGrandfather = grandfather.getParent();
		}
		
		node.setRight(grandfather);
		grandfather.setLeft(rChild);
		if(grandfather!=this.root){
			if(greatGrandfather.getData()>node.getData()){
				greatGrandfather.setLeft(node);
			}else{
				greatGrandfather.setRight(node);
			}
		}else{
			this.root=node;
			this.root.setColor(false);
			this.root.setParent(null);
		}
		return node;

	}

	public Node LRCondition(Node parent){
		Node grandfather=parent.getParent();
		Node child=parent.getRight();
		//Node lChild=parent.getLeft();
		Node childLeft=child.getLeft();

		grandfather.setLeft(child);
		child.setLeft(parent);
		parent.setRight(childLeft);

		return LLCondition(child);


	}

	public Node RRCondition(Node node){
		Node lChild=node.getLeft();
		Node grandfather=node.getParent();
		Node greatGrandfather=null;
		if(grandfather!=this.root){
			greatGrandfather = grandfather.getParent();
		}
		
		node.setLeft(grandfather);
		grandfather.setRight(lChild);
		if(grandfather!=this.root){
			if(greatGrandfather.getData()>node.getData()){
				greatGrandfather.setLeft(node);
			}else{
				greatGrandfather.setRight(node);
			}
		}else{
			this.root=node;
			this.root.setColor(false);
			this.root.setParent(null);
		}
		return node;

	}

	public Node RLCondition(Node node){
		Node grandfather=node.getParent();
		Node lChild=node.getLeft();
		//Node rChild=node.getRight();
		Node lChildRight=lChild.getRight();




		grandfather.setRight(lChild);
		lChild.setRight(node);
		node.setLeft(lChildRight);

		return RRCondition(lChild);
	}


	
}