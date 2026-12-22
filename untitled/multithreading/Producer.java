class Producer extends Thread{
	private Data data;

	public Producer(Data d){
		this.data=d;
	}

	public void run(){
		for(int i=0; i<10; i++){
			data.produce(i);
		}
	}
}