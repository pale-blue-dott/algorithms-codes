import java.util.*;



class LandAnimal extends Animal{

	public static void main(String[] args){
		//List<? extends WaterAnimal> animal =new ArrayList<>();
		//list.add(null);
		//Animal ani=new Animal();
		//animal.add(ani);
		//animal.add(new WaterAnimal());
		//animal.add(new LandAnimal());
		//System.out.println(animal);

		//Animal[] anArr=new int[3];
		//Animal[] anArr={new LandAnimal(), new WaterAnimal(), new Animal()};
		//anArr[0]=new Animal();
		//System.out.println(Arrays.toString(anArr));
		//printSum(5,6);

		//Function<String, Integer> strLen="ankit"::length;
		//System.out.println(strLen.apply());

		List<T super Integer>list=List.of(1,2,3);



	}

	public static <T extends Number> void printSum(T m, T n){
		System.out.println(m);
	}
}