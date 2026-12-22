class LinkedListStructure<T>{
	private Node<T> head;


	static class Node<T>{
		private T data;
		private Node<T> next;

		private Node(T data){
			this.data=data;
		}

		public T getNodeData(){
			return this.data;
		}

		public Node<T> getNextNode(){
			return this.next;
		}

		public void setNextNode(Node n){
			this.next=n;
		}

		public String toString(){
			return ""+this.data;
		}
	}

	public Node<T> setHeadNode(Node n){
		this.head=n;
		return this.head;
	}

	public Node<T> getHead(){
		return this.head;
	}

	public Node<T> add(T data){
		if(this.head==null){
			Node<T> temp=new Node<>(data);
			this.head=temp;
			return temp;
		}
		 Node<T> temp=this.head;
		 while(temp.next!=null){
		 	temp=temp.next;
		 }
		 temp.next=new Node<>(data);
		 return temp.next;
	}

	public String toString(){
		Node<T> temp=this.head;
		while(temp!=null){
			System.out.print(temp.data+"-->");
			temp=temp.next;
		}
		return null;
		
	}

	public Node<T> deleteNode(T n){
		Node<T> temp=this.head;
		while(temp.next!=null && temp.next.data!=n){
			temp=temp.next;
		}
		if(temp.next.data==n){
			temp.next=temp.next.next;
			return temp.next;
		}

		if(temp.next==null){
			System.out.println("Node doesnt exist.");
			return null;
		}
		return null;
	}

	public Node<T> search(T n){
		Node<T> temp=this.head;
		while(temp!=null && temp.data!=n){
			temp=temp.next;
		}
		if(temp==null){
			System.out.println("Node: "+ n + " doesn't exist");
		}else if(temp.data==n){
			System.out.println("Node: "+ n + " exists");
			return temp;
		}
		
		return null;
	}

	public Node<T> insertionAtHead(T n){
		Node temp=new Node(n);
		temp.next=this.head;
		this.head=temp;
		return this.head;

	}

	public Node<T> removeHead(){
		this.head=this.head.next;
		return this.head;
	}

	public Node<T> deleteTail(){
		Node<T> temp=this.head;
		if(temp == null || temp.next==null){
			this.head=null;
			return null;
		}
		
		while(temp.next.next!=null){
			temp=temp.next;
		}
		Node<T> deletedTail=temp.next;
		temp.next=null;
		return deletedTail;

	}

	public Node<T> insertAtPosition(T n, int x){
		int count=0;
		Node<T> newNode=new Node<>(n);
		if(x==1){
			newNode.next=this.head;
			this.head=newNode;
			return this.head;
		}
		Node<T> temp=this.head;
		++count;
		while(temp!=null && count<x-1){  // all conditions involving expreessions equating to null values should be checked first
			temp=temp.next;
			++count;
		}

		if(temp==null){  // all conditions involving expreessions equating to null values should be checked first
			System.out.println("Index beyond the LinkedList length");
			return null;
		}else if(count==x-1){
			Node<T> nextNode=temp.next;
			temp.next=newNode;
			newNode.next=nextNode;
		}
		return newNode;
	}

}

class LinkedListProblems<T> extends LinkedListStructure<T>{
	public static LinkedListStructure addTwoLLs(LinkedListStructure<Integer> linkedList1, LinkedListStructure<Integer> linkedList2){
		Node<Integer> temp1=linkedList1.getHead();
		//System.out.println(temp1.getNodeData());
		Node<Integer> temp2=linkedList2.getHead();
		//System.out.println(temp1.getNodeData());
		LinkedListStructure<Integer> linkedList3 = new LinkedListStructure<>();

		int value1=0; int value2=0; int value3=0; int carry=0;

		while(temp1!=null || temp2!=null){
			if (temp1!=null){
				value1=temp1.getNodeData();
				temp1=temp1.getNextNode();				
			}else{
				value1=0;
			}
			if(temp2!=null){
				value2=temp2.getNodeData();
				temp2=temp2.getNextNode();
			}else{
				value2=0;
			}
			value3=(value1+value2)%10+carry;
			carry=(value1+value2)/10;
			linkedList3.add(value3);
		}
		if(carry!=0){
			linkedList3.add(carry);
		}


		return linkedList3;
	}

	public static LinkedListStructure filterEvenOddNodes(LinkedListStructure ll){
		Node evenNodes=null; Node oddNodes=null; Node connectorNode=null;
		Node temp=ll.getHead();
		if(ll.getHead()!=null && ll.getHead().getNextNode()!=null){
			oddNodes=ll.getHead();
			evenNodes=ll.getHead().getNextNode();
			connectorNode=evenNodes;
		}
		while(evenNodes.getNextNode()!=null && evenNodes.getNextNode().getNextNode()!=null){
			Node nextOddNode=evenNodes.getNextNode();
			Node nextEvenNode=evenNodes.getNextNode().getNextNode();
			oddNodes.setNextNode(nextOddNode);
			evenNodes.setNextNode(nextEvenNode);
			oddNodes=oddNodes.getNextNode();
			evenNodes=evenNodes.getNextNode();
		}
		if(evenNodes.getNextNode()==null){
			oddNodes.setNextNode(connectorNode);
			
		}else if(evenNodes.getNextNode().getNextNode()==null){
			oddNodes.setNextNode(evenNodes.getNextNode());
			oddNodes=oddNodes.getNextNode();
			oddNodes.setNextNode(connectorNode);
			evenNodes.setNextNode(null);
		}
		return ll;
	}

	public static LinkedListStructure sortLLOf012s(LinkedListStructure ll){
		Node temp=ll.getHead();
		Node zeros=null;
		Node ones=null; Node firstOnesNode=null;
		Node twos=null; Node firstTwosNode=null;

		while(temp!=null){
			int value=(int)temp.getNodeData();
			if(value==0){
				if(zeros==null){
					zeros=temp;
				}else{
					zeros.setNextNode(temp);
					zeros=temp;
				}
			}else if(value==1){
				if(ones==null){
					ones=temp;
					firstOnesNode=ones;
				}else{
					ones.setNextNode(temp);
					ones=temp;
				}
			}else{
				if(twos==null){
					twos=temp;
					firstTwosNode=twos;
				}else{
					twos.setNextNode(temp);
					twos=temp;
				}
			}
			temp=temp.getNextNode();
		}
		if(zeros!=null){
			zeros.setNextNode(firstOnesNode);
		}
		if(ones!=null){
			ones.setNextNode(firstTwosNode);
		}
		if(twos!=null){
			twos.setNextNode(null);
		}
		return ll;
	}

	public static LinkedListStructure reverseALL1(LinkedListStructure ll){
		Node temp=ll.getHead();
		if(temp.getNextNode()==null){
			return ll;
		}
		Node prev=temp;
		temp=prev.getNextNode();
		prev.setNextNode(null);
		Node future=temp.getNextNode();
		while(temp!=null){
			future=temp.getNextNode();
			temp.setNextNode(prev);
			prev=temp;
			temp=future;
		}
		ll.setHeadNode(prev);
		return ll;

	}

	public static Node reverseAll2(LinkedListStructure ll){
		Node node=ll.getHead();
		return reverseAll2(ll, node);

	}

	public static Node reverseAll2(LinkedListStructure ll, Node node){
		if(node.getNextNode()==null){
			return node;
		}
		Node nextNode=reverseAll2(ll, node.getNextNode());
		Node nextOne=node.getNextNode();
		nextOne.setNextNode(node);
		node.setNextNode(null);
		return nextNode;
	}
} 

class LinkedListClient{
	public static void main(String[] args){
		LinkedListStructure<Integer> l1=new LinkedListStructure<>();
		//ll1.add(1); ll1.add(2); ll1.add(3); ll1.add(4); ll1.add(5);
		//l1.add(1); l1.add(2); l1.add(2); l1.add(2); l1.add(1); l1.add(1); l1.add(1);
		l1.add(1); l1.add(2); l1.add(3); l1.add(4); l1.add(5); l1.add(6); l1.add(7);
		System.out.println(l1);



		//System.out.println(ll1);
		//ll1.deleteNode(3);
		//System.out.println(ll1);
		//ll1.search(80);
		//ll1.insertAtPosition(5,5);
		//System.out.println(ll1);
		//ll1.deleteTail();
		//System.out.println(ll1);
		//LinkedListStructure<Integer> ll2=new LinkedListStructure<>();
		//ll2.add(9); ll2.add(8); ll2.add(7); ll2.add(6); ll2.add(5);
		//System.out.println(ll2);
		//LinkedListStructure ll3=LinkedListProblems.addTwoLLs(ll1,ll2);
		//System.out.println(ll3);

		//System.out.println(LinkedListProblems.filterEvenOddNodes(ll1));
		//System.out.println(LinkedListProblems.sortLLOf012s(l1));
		LinkedListStructure.Node<Integer> node=LinkedListProblems.reverseAll2(l1);
		//System.out.println(node.getNodeData());
		while(node!=null){
			System.out.print(node.getNodeData()+"-->");
			node=node.getNextNode();
		}
		System.out.println("null");
		




	}
}