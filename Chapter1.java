class Chapter1{

	public static void allEqual(int m, int n, int x){
		if (m==n && n==x)
			System.out.println("All Equal");
		else
			System.out.println("All Unequal");
	}

	public static boolean betweenZeronOne(float m, float n){
		boolean flag=false;
		if((m >0 && m<1) && (n>0 && n<1)){
			flag=true;
			return flag;
		}
		return flag;
	}

	public static void forSum(int n){
		int sum=0;
		for(int i = 0; i< 1000; i=i+1)
			for(int j=0; j<n; j++)
				sum++;
		
		System.out.println(sum);
	}

	public static void booleanArray(boolean[] [] arr){
		String[] [] a = new String[arr.length][arr[0].length];
		for (int i =0; i<arr.length; i++){
			for(int j=0; j<arr[0].length; j++){
				if(arr[i][j]==true)
					a[i][j]="*";
				else
					a[i][j]="#";
				System.out.print(a[i][j]);
			}
			System.out.println();
			
		}
	}

	public static void changeIndex(){
		int[] arr = {1,2,3,4,5,6,7,8,9,10};
		int[] a = new int[arr.length];
		for(int i=0; i<arr.length; i++)
			a[i] = arr[arr[i]];

		for(int i=0; i<a.length; i++)
			System.out.println(a[i]);
	}

	public static int mystery(int a, int b){
		if(b==0) return 0;
		else if(b%2==0) return mystery(a+a, b/2);
		return mystery(a+a, b/2) + a; 
	}

	public static int recurFib(int n){
		if (n==0) return 0;
		else if (n==1) return 1;
		return recurFib(n-1)+recurFib(n-2);
	}

	public static int arrayFib(int n){
		int[] a = new int[n+1];
		a[0]=0; a[1]=1;
		int sum=0;
		for(int i=2; i<=n; i++){
			a[i]=a[i-1]+a[i-2];
			sum=a[i];
		}
			
		return sum;

	}




			

	
	

	

	public static void main(String[] args){
		//allEqual(6,6,6);
		//System.out.println(betweenZeronOne(0.1f,0.6f));
		//forSum(3);
		//System.out.println((char) ('a' + 4));
		//forLoop(15);

		//boolean[] [] boolArr = {{true, false, false}, {true, true, true}, {false, false, true}};
		//booleanArray(boolArr);
		//changeIndex();

		//System.out.println(mystery(2,25));
		//System.out.println(mystery(3,11));
		//System.out.println(recurFib(8));
		//System.out.println(arrayFib(8));


		
	}
			


}