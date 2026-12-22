class WaitAndNotify extends Thread{
	public static void main(String[] args){
		WaitAndNotify thread1=new WaitAndNotify10\
		();
		thread1.start();
	}


	public void run(){
		for(int i=0; i<10; i++){
			System.out.println(i);
		}
	}
}