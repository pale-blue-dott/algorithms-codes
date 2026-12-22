class LinkedList{
	public Node head;

	public static void main(String[] args){
		LinkedList ll=new LinkedList();
		add(ll,1); ll.add(ll, 2); ll.add(ll, 3); ll.add(ll, 4); ll.add(ll, 5);
		seeLL(ll);

	}

	

	public static void seeLL(LinkedList l){

		Node curr=l.head;
		while(curr!=null){
			System.out.print(curr.data+"-->");
			curr=curr.next;
		}
		System.out.println("null");
	}

	public static Node delete(LinkedList l, int e){
		Node curr=l.head;
		while(curr.next.data!=e){
			curr=curr.next;
		}
		curr.next=curr.next.next;
		return l.head;
	}

	public static Node add(LinkedList l, int e){
		if(l.head==null){
			l.head=new Node(e);
		}else{
			Node curr=l.head;
			while(curr.next!=null){
				curr=curr.next;
			}
			curr.next=new Node(e);
		}
		return l.head;
	}

	public String toString(){
		seeLL(this);
		return "";
	}

	
}

class Node{
	public int data;
	public Node next;

	public Node(int data){
		this.data=data;
		this.next=null;
	}

	public String toString(){
		return ""+this.data;
	}

}