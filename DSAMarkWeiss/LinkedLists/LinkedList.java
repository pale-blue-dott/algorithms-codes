class Node{
	int data;
	Node next;

	protected Node(int data){
		this.data=data;
		this.next=null;
	}

	public Node(int data, Node other){
		this.data=data;
		this.next=other;
	}
}


public class LinkedList{
	private Node head;
	

	public static void main(String[] args){
		LinkedList ll=new LinkedList();
		ll.insert(0);
		ll.insert(1);
		ll.insert(2);
		ll.insert(53);
		traverse(ll);
		ll.reverseLL();
		traverse(ll);
		
	}

	public Node insert(int data){
		Node node=new Node(data);
		if(this.head==null){
			this.head=node;
			return this.head;
			
		}
		Node current=this.head;
		while(current.next!=null){
			current=current.next;
		}
		current.next=new Node(data);
		return current.next;
	}

	public Node reverseLL(){
		Node first=null;
		Node second=this.head;
		if(second==null){
			return null;
		}
		else if(second.next==null){
			return second;
		}
		while(second!=null){
			Node third=second.next;
			second.next=first;
			first=second;
			second=third;
		}
		this.head=first;
		return this.head;
	} 

	public Node reverseLLRec(Node current){
		if(current.next==null){
			return current;
		}
		return current;
		
	}

	public static void traverse(LinkedList l){
		Node current=l.head;
		while(current!=null){
			System.out.print(current.data+"-->");
			current=current.next;
		}
		System.out.println("null");
		
	}

	
}
