class OuterClass{
	class NestedClass{
		public String sayName(){
			return "Ankita";
		}
	}

	public static void main(String[] args){
		OuterClass.NestedClass on = new OuterClass().new NestedClass();
		System.out.println(on.sayName());
		OuterClass oc=new OuterClass();
		OuterClass.NestedClass nc=oc.new NestedClass();
		System.out.println(nc.hashCode());
		System.out.println(on.hashCode());

	}
}