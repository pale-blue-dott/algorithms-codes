import java.util.Objects;

class AVLTree{
	private AVLNode root;
	
	class AVLNode{
		private int data;
		private int height;
		private AVLNode left;
		private AVLNode right;

		public AVLNode(int data){
			this.data=data;
			this.height=1;
		}

		

		public int getHeight(){
			return this.height;
		}

		public void setNodedata(int data){
			this.data=data;
		}

		public int setHeight(int value){
			this.height=value;
			return this.height;
		}

		public int getNodeData(){
			return this.data;
		}

		public AVLNode setLeftNode(AVLNode node){
			this.left=node;
			return this;
		}

		public AVLNode setRightNode(AVLNode node){
			this.right=node;
			return this;
		}

		public AVLNode getLeftNode(){
			return this.left;
		}

		public AVLNode getRightNode(){
			return this.right;
		}

		public boolean hasRightNode(){
			return this.right!=null;
		}

		public boolean hasLeftNode(){
			return this.left!=null;
		}

		public String toString(){
			return this.data+"";
		}

	}

	public static void main(String[] args){
		AVLTree avl = new AVLTree();
		avl.insert(4);
		avl.insert(3);
		avl.insert(1);
		avl.insert(0);
		avl.insert(-1);
		avl.insert(-2);
		avl.insert(-3);
		avl.delete(0);
		

		System.out.println(avl);
		//System.out.println(avl.updateHeight(avl.getRootNode()));

		
	}

	public AVLNode delete(int value){
		AVLNode node = this.getRootNode();
		AVLNode parent = node;
		AVLNode child=null;
		
		while(true){
			if(node==null){
				System.out.println("The given data does not exists");
				return null;
			}else if(node.getNodeData()>value){
				parent=node;
				node=node.getLeftNode();
			}else if(node.getNodeData()<value){
				parent=node;
				node=node.getRightNode();
			}
			else if(node.getNodeData()==value){
				if(node.hasLeftNode() && !node.hasRightNode()){
					if(parent.getNodeData()<value){
						parent.setRightNode(node.getLeftNode());
					}else{
						parent.setLeftNode(node.getLeftNode());
					}
				}else if(node.hasRightNode() && !node.hasLeftNode()){
					if(parent.getNodeData()>value){
						parent.setLeftNode(node.getRightNode());
					}else{
						parent.setRightNode(node.getRightNode());
					}

				}else if(!node.hasRightNode() && !node.hasLeftNode()){
					if(parent.getRightNode()==node){
						parent.setRightNode(null);
					}else{
						parent.setLeftNode(null);
					}
				}else{
					AVLNode deletedNode=node;
					child=node.getLeftNode();
					AVLNode temp=child;
					while(child.hasRightNode()){
						temp=child;
						child=child.getRightNode();
					}
					temp.setRightNode(null);
					node.setNodedata(child.getNodeData());
					child.setNodedata(node.getNodeData());
					return child;
				}
				return rebalance(parent,value);
			}
		}
	}

	public AVLNode getRootNode(){
		return this.root;
	}

	public int updateHeight(AVLNode node){
			int left=0, right=0, height=0;
			if(node==null){
				return 0;
			}

			if(node.getLeftNode()== null && node.getRightNode()==null){
				return 1;
			}

			if(node.hasLeftNode()){
				left=updateHeight(node.getLeftNode());
			}

			if(node.hasRightNode()){
				right=updateHeight(node.getRightNode());
			}
			
			height=1+Math.max(left, right);
			node.setHeight(height);
			//System.out.println("height of node "+ node.getNodeData() + " is: "+ node.getHeight());
			return height;

	}


	public boolean isNodeUnbalanced(AVLNode node){
		return balanceFactor(node)<-1 || balanceFactor(node)>1;
			
	}

	private int balanceFactor(AVLNode node){
		int left=updateHeight(node.getLeftNode());
		int right = updateHeight(node.getRightNode());
		return left-right;
	}

	public AVLNode insert(int data){
		this.root=insert(this.root, data);
		return this.root;
	} 

	
	public AVLNode insert(AVLNode node, int data){
		if(node==null){
			return new AVLNode(data);
		}

		if(data<node.getNodeData()){
			node.setLeftNode(insert(node.left, data));
		}
		if(data>node.getNodeData()){
			node.setRightNode(insert(node.right, data));

		}
		if(data==node.getNodeData()){
			System.out.println("Node with given value already exists");
			return node;
		}
		
		AVLNode rotatedNodeRoot=node;
		
		return rebalance(rotatedNodeRoot, data);
	}

	private AVLNode rebalance(AVLNode node, int data){
		if(isNodeUnbalanced(node)){
			int bf=balanceFactor(node);
			//System.out.println("Balance Factor of node "+ node.getNodeData()+" is: "+bf);
			
			if(bf>1 && data<node.getLeftNode().getNodeData()){
				node=LLRotation(node);
			}else if(bf>1 && data>node.getLeftNode().getNodeData()){
				node=LRRotation(node);
			}else if(bf<-1 && data>node.getRightNode().getNodeData()){
				node=RRRotation(node);
			}else{
				node=RLRotation(node);
			}
		}
		return node;
	}

	public AVLNode LLRotation(AVLNode node){
			AVLNode l=node.getLeftNode();
			AVLNode lr = l.getRightNode();
			l.setRightNode(node);
			node.setLeftNode(lr);
			updateHeight(l);
			return l;
	}
	public AVLNode RRRotation(AVLNode node){
			AVLNode r=node.getRightNode();
			AVLNode rl=r.getLeftNode();

			r.setLeftNode(node);
			node.setRightNode(rl);
			updateHeight(r);
			return r;

	}
	public AVLNode LRRotation(AVLNode node){
			AVLNode l=node.getLeftNode();
			AVLNode lr=l.getRightNode();
			AVLNode lrl= l.getRightNode().getLeftNode();

			node.setLeftNode(lr);
			lr.setLeftNode(l);
			l.setRightNode(lrl);

			return LLRotation(node);
	}

	public AVLNode RLRotation(AVLNode node){
			AVLNode r=node.getRightNode();
			AVLNode rl=r.getLeftNode();
			AVLNode rlr=rl.getRightNode();

			node.setRightNode(rl);
			rl.setRightNode(r);
			r.setLeftNode(rlr);

			return RRRotation(node);
	}

	private void iterateTree(AVLNode node){
		int value=node.getNodeData();
		String value1; 
		if(value<0){
			value1="("+value+")";
		}else{
			value1=value+"";
		}
		System.out.println(printNodeValue(node.getLeftNode())+": <-----" + value1 +" -----> :"+ printNodeValue(node.getRightNode()));
		if(!Objects.isNull(node.getLeftNode())){
			iterateTree(node.getLeftNode());
		}
		if(!Objects.isNull(node.getRightNode())){
			iterateTree(node.getRightNode());
		}	
	}


	public boolean isBST(AVLNode node){
		return false;
	}

	private Integer printNodeValue(AVLNode node){
		if (node==null){
			return null;
		}
		return node.getNodeData();
	}

	public String toString(){
		iterateTree(this.root);
		return null;
	}

	
			
}