class LinkedListProblems2{
	public static void main(String[] args){
		Node n1=createLLFromArray(new int[]{1,2,3,4});
		Node n2=createLLFromArray(new int[] {2,5,6,7});
		Node head=mergeSortedLL(n1,n2);
		Node head1=createLLFromArray(new int[]{2,2,3,4});
		//seeLL(head);

		Node removedN =createLLFromArray(new int []{0,1,1,2,34,5,1,1,1});
		Node removedNHead=deleteAllN(removedN, 1);
		seeLL(removedNHead);


	}

	public static Node add1ToLL(Node node){
		int carry=0;
		
		if(node.next==null){
			int sum=node.data+1;
			carry=sum/10;
			node.data=sum%10;
			return node;
		}
		int sum=node.data+carry;
		node.data=sum%10;
		carry=sum/10;
		sum=0;
		if(node==head && carry!=0){
			Node newNode = new Node(carry);
			newNode.next=head;
			return newNode;
		}
		return node;


	}


	private static Node deleteAllN(Node n, int m){
	
		//Node removedN=null;

		Node test=new Node(-1);
		Node curr=test;
		test.next=n;
		//System.out.println(test.data);

		while(test!=null){

			Node temp=test.next;
			//System.out.println(temp.data);
			
			
			while(temp!=null && temp.data==m){
				temp=temp.next;
			}
			if(temp==null){
				test.next=null;
				return curr.next;
			}
		
			test.next=temp;
			//System.out.println(curr.next.data);
			test=temp;
		}
		return curr.next;

	}

	private static void seeLL(Node n){
		while(n!=null){
			System.out.print(n.data+"-->");
			n=n.next;
		}
		System.out.println("NULL");
	}

	private static Node createLLFromArray(int[] arr){
		Node temp=new Node(arr[0]);
		//System.out.printlntemp.data);
		Node head=temp;
		for(int i=1; i<arr.length; i++){
			Node temp2=new Node(arr[i]);
			temp.next=temp2;
			temp=temp.next;
		}
		return head;
	}

	public static Node mergeSortedLL(Node n1, Node n2){

		Node curr1=n1;
		Node curr2=n2;
		Node temp=null;
		if(n1.data<=n2.data){
			temp=n1;
			n1=n1.next;
		}else{
			temp=n2;
			n2=n2.next;
		}
		Node head=temp;

		while(n1!=null && n2!=null){
			if(n1.data<=n2.data){
				temp.next=n1;
				temp=n1;
				n1=n1.next;
			}else{
				temp.next=n2;
				temp=n2;
				n2=n2.next;
				
			}
		}
		if(n1==null){
			temp.next=n2;
		}else{
			temp.next=n1;
		}
		return head;
		
	}
}