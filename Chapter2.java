import java.lang.String;


class Chapter2{
	public static boolean isPalindrome(String s){
		int n=s.length();
		for(int i=0; i<n/2; i++)
			if (s.charAt(i)!=s.charAt(n-i-1))
				return false;
			return true;
		
	} 
	/*

	public static boolean isPalindrome(String s){
		int n = s.length();
		for(int i=0; i<=n/2; i++)
			if(s.charAt(i)!=s.charAt(n-1-i))
				return false;
			return true;
	}
*/
	public static void printhello(){
		String string1 = "hello"; 
		String string2 = string1; 
		string1 = "world"; 
		System.out.println(string1); 
		System.out.println(string2);
	}

	public static void toUpperLower(){
		String s = "Hello World";
		s.toUpperCase();
		s.substring(6, 11); 
		System.out.println(s);
	}

	public static String mystery(String s){
		int len = s.length();
		if (len<=1) return s;
		String a = s.substring(0, len/2);
		String b = s.substring(len/2, len);
		System.out.println(s);
		System.out.print("b-> "+b+" , a-> : "+a);
		System.out.println("  => "+b+a);
		return mystery(b) + mystery(a);

		}

	public static void getLength(String s){
		System.out.println(s.toLowerCase());
	}

	
	public static void main(String[] args){
		//System.out.println(isPalindrome("p"));
		//printhello();
		//toUpperLower();
		System.out.println(mystery("Hello"));
		String s1 = "ankit";
		getLength(s1.toUpperCase());

	}
}