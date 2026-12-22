public class EnclosingClass { 
	private int i,j; 
	private class MemberClass { 
		private int i;  public int j; 

		public void aMethod( int i ) { 
		int a = i;                    // Assign param to a 
		int b = this.i;               // Assign member's i to b 
		int c = EnclosingClass.this.i;// Assign top 
		int d = j;                    // Assign member's j to d 
		}
	} 

	public void aMethod() { 
		MemberClass mem = new MemberClass(); 
		mem.aMethod( 10 ); 
		System.out.println( mem.i + mem.j );  // is this a bug? 
	}
}