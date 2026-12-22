public class MyRunnable implements Runnable{

	public MyRunnable(){
		new Thread(this).start();
	}

	public void run(){
		for(int i=0; i<99; i++)
		System.out.println("Ankit Kumar");
	}

	public static void main(String[] args){
		MyRunnable myRun=new MyRunnable();
	}
} 