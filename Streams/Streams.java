import java.util.stream;
import java.util.stream.Collectors;
import java.util.*;


class Streams{
	/*
	1. collections -> streams -> streams api methods
	    popular methods in stream api : 1.filter() - filter data from stream based on some collections
	                                    2.map() - executes specified operation on each data of the stream.
	                                    3.collect() - collect stream data inside a collection
	                                    4.sorted() - sorts data based of the stream
	                                    5.count() - counts data that constitute the stream
	                                    6.distinct() - collectes the distinct data of the stream
	                                    7.min()/max() - ... 
        **Note:we use lambda expression to process the data inside a stream.

	*/

	public static void main(String[] args){
		List<Integer> list=Arrays.asList(48,84,98,465,982,25,29); 
		ArrayList<Integer> evenList=new ArrayList<>();
		evenList=list.stream().filter(data->data%2==0).collect(Collectors.toList());
	}

	List<? extends String> myList=List.of("ankit", "kumar");


}