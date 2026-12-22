class Node{
	String data;
	int empId;
	Node next;

	public Node(String data){
		this.data=data;
		this.next=null;
	}

	public String toString(){
		return this.data;
	}
}

class LinkedList{
	Node head;

	public static void main(String[] args){
		LinkedList l1=new LinkedList();
		String[] arr={"Chhotu", "Pankaj", "Ankit", "Adi", "Pritam"};
		for(String name: arr){
			l1.insert(name);
		}
		l1.printLL();

	}



	public Node insert(String data){
		Node node =new Node(data);
		if(this.head==null){
			this.head=node;
			return node;
		}
		Node curr=this.head;
		while(curr.next!=null){
			curr=curr.next;
		}
		curr.next=node;
		return node;
		
	}

	public void printLL(){
		Node node=this.head;
		while(node!=null){
			System.out.print(node+"-->");
			node=node.next;
		}
		System.out.println("null");
	}

}