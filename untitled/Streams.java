import java.util.List;
import java.util.Arrays;

class Streams{
	public static String changeStr(String str){
		return str;
	}

	public static void main(String[] args){
		Integer[] salary={4500, 7643,1200, 8763,2155, 50000};
		List<Integer> salList=(List<Integer>)Arrays.asList(salary);
		System.out.println(salList.stream().filter((Integer sal)->sal>5000).count());

		
		System.out.println(changeStr("Ankit" -> "Ankit"+"a"));
		

	}
}