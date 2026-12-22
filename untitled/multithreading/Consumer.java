class Consumer extends Thread{
	private Data data;

	public Consumer(Data d){
		this.data=d;
	}

	public void run(){
		for(int i=0; i<10; i++){
			data.consume();
		}
	}
}