class StringProblems{

	public static void main(String[] args){
 		System.out.println(stringReversal("bachkani"));
 		System.out.println(sentReversal("cg"));
 		final String name=null;
 		name="ankit";
 		System.out.println(name);


	}

	public static String sentReversal(String sentence){
		int i=0;
		int j=0;
		String revStr="";
		while(j<sentence.length()){
			if (sentence.charAt(j)==' ') {
				revStr=revStr+stringReversal(sentence.substring(i, j))+' ';

				i=j+1;
			}
			j++;
		}
		revStr=revStr+stringReversal(sentence.substring(i, j));
		return revStr;
	}

	public static String stringReversal(String str){
		String newStr="";
		for(int i=str.length()-1; i>=0; i--){
			newStr=newStr+str.charAt(i);
		}
		return newStr; 

	}

	

}