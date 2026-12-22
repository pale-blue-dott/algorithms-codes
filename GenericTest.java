class GenericTest<T>{
	private T amount;

	public GenericTest(T t){
		this.amount=t;
	}


	public <? extends Number> String getString(T str){
		return str.toString();
	}

	public static void main(String[] args){
		GenericTest<String> string=new GenericTest<>("2");
		System.out.println(string.<Integer>getString(123).charAt(1));

	}



}