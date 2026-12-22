class LinkedListProblems1 {
	 

	public static void main(String[] args){
		LinkedList l1 = new LinkedList();
		
		Node headp=printFromArray(l1,new int[]{1,2,3,4,5,6});
		l1.head=headp;
		//LinkedList.seeLL(lp1);
		//removeNthNode(lp1, 3);
		//System.out.println(lp1);
		//System.out.println(findMiddleElement(lp1));
		LinkedList l2 = new LinkedList();
		Node n=printFromArray(l2, new int[] {1,2,3,4,5,6,54,32,13,5567,89});
		l2.head=n;
		//System.out.println(isLLAPalindrom(lp2));
		Node reversedHead=reverseLinkedList(l2.head);
		l2.head=reversedHead;
		System.out.println(l2);
		Node head3=addTwoNumbers(l1,l2);
		LinkedList l3=new LinkedList();
		l3.head=head3;
		System.out.println(l3);
		LinkedList l4=new LinkedList();
		Node head4=printFromArray(l4, new int[]{1,2,3,4,5,6,7,8,9});
		head4.next.next.next.next=head4;
		l4.head=head4;
		Node intersectionNode =new Node(80);
		l4.head.next.next.next=intersectionNode;
		l2.head.next.next=intersectionNode;
		System.out.println("l3: "+l3);
		System.out.println("l4: "+l4);

		LinkedList l5=new LinkedList();
		Node head5=printFromArray(l5, new int[]{1,2,3,4,5,6,7,8,9});
		l5.head=head5;

		LinkedList l6=new LinkedList();
		Node head6=printFromArray(l6, new int[]{1,2,3});
		l6.head=head6;

		//System.out.println("linkedlist is cyclic: "+isCyclic(l4));
		System.out.println("intersection is at: "+findIntersection(l6.head, l5.head));

		

	}

	public static Node findIntersection(Node n1, Node n2){
		Node curr1=n1;
		Node curr2=n2;

		while(curr1!=null){
			while(curr2!=null){
				if(curr1==curr2){
					return curr1;
				}
				System.out.println("curr2 data:"+curr2.data);
				curr2=curr2.next;
			}
			System.out.println("curr1 data:"+curr1.data);
			curr1=curr1.next;
		}
		return null;
	}

	public static boolean isCyclic(LinkedList l){
		Node curr=l.head;
		Node curr2=curr;

		while(curr.next!=null && curr2.next.next!=null){
			curr2=curr2.next.next;
			curr=curr.next;
			if(curr==curr2){
				return true;
			}
		}
		return false;
	} 

	public static Node addTwoNumbers(LinkedList l1, LinkedList l2){
		Node head1=reverseLinkedList(l1.head);
		Node head2=reverseLinkedList(l2.head);
		int carry=0; int sum=0;
		int data1=0; int data2=0;
		while(head1!=null || head2!=null){
			if(head1==null){
				data1=0;
			}else{
				data1=head1.data;
				head1=head1.next;
			}

			if(head2==null){
				data2=0;

			}else{
				data2=head2.data;
				head2=head2.next;	
			}
			int rem=(data1+data2)%2;
			sum=sum+rem;
			return null;

		}
		return null;
		



	}

	public static boolean isLLAPalindrom2(LinkedList l){
		Node midNode=findMiddleElement(l);
		Node newHead=reverseLinkedList(midNode);
		Node curr=l.head;
		while(midNode!=null && curr!=null){
			if(newHead.data!=curr.data){
				return false;
			}
			curr=curr.next;
			newHead=newHead.next;
		}
		if(midNode==null || curr==null){
			return false;
		}
		return true;

	}

	private static Node reverseLinkedList(Node curr){
		if(curr.next==null){
			return curr;
		}
		Node newHead=reverseLinkedList(curr.next);
		curr.next.next=curr;
		curr.next=null;
		return newHead;

	}

	private static Node reverseLL(Node pre, Node curr){
		if(curr==null){
			return pre;
		}
		Node future=curr.next;
		curr.next=pre;
		if(pre==null){
			System.out.println("pre: null" );
		}else{
			System.out.println("pre: "+pre.data);
		}
		

		System.out.println("curr: "+curr.data);

		return reverseLL(curr,future);

		

	}





	private static Node recurTraverse(Node node){
		if(node.next!=null){
			return recurTraverse(node.next);
		}
		return node;
	}

	private static boolean isStringAPalindrom(String s){
		String isPal="";
		for(int i=s.length()-1; i>=0; i--){
			isPal+=s.charAt(i);
		}
		return s.equals(isPal);
	}

	public static boolean isLLAPalindrom(LinkedList l){
	/*	Node curr=l.head;
		Node temp=recurTraverse(curr);
		if(curr==temp){
			curr=curr.next;    */
		String test="";
		Node curr=l.head;
		while(curr!=null){
			test=test+curr.data;
			curr=curr.next;
		}
		return isStringAPalindrom(test);
		
	}

	public static Node findMiddleElement(LinkedList l){
		Node curr1=l.head;
		Node curr2=curr1;

		while(curr2.next!=null && curr2.next.next!=null){
			curr1=curr1.next;
			curr2=curr2.next.next;

		}
		return curr1;


	}

	public static Node removeNthNode(LinkedList l, int n){
		Node curr=l.head;  
		int count=1;
		if(n==1){        // 2. we handle this case exclusively coz we wont have first node reference
			l.head=curr.next;
			return l.head;
		}

		while(count<n-1){  // 1.algorithm need to have 3 consucutive node references
			if(curr.next.next==null){
				System.out.println("input out of range");  // we handle this case exclusively, coz we wont have last 
				return null;                               // node reference
		}
			curr=curr.next;
			++count;
		}
		
		curr.next=curr.next.next;
		return l.head;
	}





	public static Node printFromArray(LinkedList l, int[] arr){
	/*	
		Node curr=this.head;
		curr=new Node(arr[0]);// a new memory address is assigned to curr : curr nolonger points to where this.head points.
		System.out.println(this.head);
		for(int i=1; i<arr.length; i++){
			curr=new Node(arr[i]);
			curr=curr.next; 
		}
		return this.head;

	}  */
		//l.head=new Node(arr[0]);
		Node curr=new Node(arr[0]);
		l.head=curr;
		
		for(int i=1; i<arr.length; i++){
			curr.next=new Node(arr[i]);
			curr=curr.next;
		}
		return l.head;
	}



	






}