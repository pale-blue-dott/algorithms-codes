class Node{
	public int data;
	public Node next;

	public Node(int data){
		this.data=data;
		this.next=null;
	}
} 

public class LinkedList{
	private Node head;

	public static void main(String[] args){
		LinkedList ll=new LinkedList();
		ll.addNode(0);
		ll.addNode(1);
		ll.addNode(2);
		printLL(ll);

	}

	public Node addNode(int data){
		if(this.head==null){
			this.head=new Node(data);
			return this.head;
		}
		Node current=this.head;
		while(current.next!=null){
			current=current.next;
		}
		current.next=new Node(data);
		return this.head;	
	}
	public void deleteNode(int data){
		Node current=this.head;
		while(current.next.data!=data){
			current=current.next;
		}
		current.next.next=current.next;
	}

	public static void printLL(LinkedList l){
		Node current=l.head;
		while(current!=null){
			System.out.print(current.data +"-->");
			current=current.next;

		}
	}
}