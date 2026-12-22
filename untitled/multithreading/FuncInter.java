interface ABC{
	public String getName();
}

class FuncInter{
	public static void main(String[] args){
		ABC abc=new ABC(){
			public String getName(){
				return "Ankit";
			}
		};
		System.out.println(abc.getName());
		ABC xyz=new ABC(){
			public String getName(){
				return "Kumar";
			}
		};
		System.out.println(xyz.getName());
	}
}