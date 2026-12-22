import java.util.Arrays;

class Human{
	private String[] name;

	Human(int capacity){
		this.name = /*(String[])new Object[capacity]*/ new String[capacity];
	}

	public String[] getNames(){
		return Arrays.toString(name);
	}

	public void setName(String name){
		name.add(name);
	}

	public static void main(String[] args){
		Human ankit = new Human(2);
		ankit.setName("Ankit");
		System.out.println(strStr("ankitabhi", "abhi"));
		Human human = null;
    	System.out.println(human);
		
		
	}

	public static int strStr(String haystack, String needle) {
        int leng = needle.length();
        for(int i=0; i<haystack.length(); i++){
            if (haystack.substring(i, i+leng-1)==needle){
                return i;
            }
        }
        
    }

   


}