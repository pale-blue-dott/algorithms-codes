class JavaIdentity{
	private String data;

	public JavaIdentity(String msg){
		this.data=msg;
	}

	public void showData(){
		System.out.println(this.data);
	}

	public static void main(String[] args){
		JavaIdentity jI = new JavaIdentity("Ankitwa");
		JavaIdentity other=jI;
		if (other==jI) System.out.println("Equal");
		else System.out.println("Unequal");
		other.showData();

	}
}