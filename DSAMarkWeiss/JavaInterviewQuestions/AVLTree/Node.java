class Node{
	int data;
	int height;
	Node left;
	Node right;

	Node(int data){
		this.data=data;
		this.height=1;   // we set it to 1 coz in case a node has only one child
		this.left=null;  // height of it left child will also be 0 and its right child will also be 0 which is a blunder  
		this.right=null; // there should be an imbalance of 1, either set new node height = 0 and if node == null return -1/ 
	}

	public String toString(){
		return Integer.toString(this.data);
	}

}