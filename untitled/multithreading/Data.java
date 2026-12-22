class Data{
	private int data;

	public synchronized void produce(int data){
		this.data=data;
		System.out.println("produce: "+data);
		
	 } 

	 public synchronized void consume(){
	 	System.out.println("consume: "+data);
	 	
	 }
}