import java.util.Arrays;
import java.util.HashMap;


class Sort0s1s2s{
	public static void main(String[] args){
		//System.out.println(Arrays.toString(sort0s1s2s(new int[]{2,2,2,1,1,2,2})));// 2,1,0
		//System.out.println(majorityElements2(new int[]{2,2,2}));
		System.out.println(mooreAlgo(new int[]{1,0,1,2,3,4,55,55,55,55,55}));
		int[] expr={1,2,3};
		for(int i=4; i<expr.length; i++){
			System.out.println(expr[i]);
		}
	}

	public static int mooreAlgo(int[] arr){
		int majority=arr[0];
		int count=1;
		for(int i=1; i<arr.length; i++){
			if(arr[i]==majority){
				++count;
			}else if(count==0){
				majority=-1;
			}else{
				--count;
			}
			if(count==-1){
				majority=arr[i];
				count=0;
			}
		}
		if(count>0){
			return majority;
		}else{
			return -1;
		}

	}

	public static int majorityElements2(int[] arr){
		for(int i=0; i<arr.length; i++){
			int count=1;
			for(int j=i+1; j<arr.length; j++){
				if(arr[j]==arr[i]){
					++count;
					if(count>arr.length/2){
						return arr[j];
					}
				}
			}
		}
		return -1;
	}

	

	public static int majorityElements(int[] arr){
		HashMap<Integer, Integer> map=new HashMap<>();

		for(int i=0; i<arr.length; i++){
			if(map.containsKey(arr[i])){
				map.put(arr[i],map.get(arr[i])+1);
				if(map.get(arr[i])>arr.length/2){
					return arr[i];
				}
			}else{
				map.put(arr[i],1);
			}
		}
		return -1;
	}

	public static int[] sort0s1s2s(int[] arr){
		int zeros=-1;
		int ones=-1;
		int twos=-1;

		for(int i=0; i<arr.length; i++){
			int temp=arr[i];
			if(temp==0){
				arr[i]=2;
				arr[++zeros]=0;
				arr[++ones]=1;
				
			}else if(temp==1){
				arr[++ones]=1;
				arr[i]=2;
				twos=i;

			}else{
				++twos;
			}
		}
		return arr;
	}
}