  /* Chapter1Book */

  import java.util.Arrays;

 class Chapter1{
 	public static void main(String[] args){
 		//System.out.println(maximumSubsequenceSum(new int[]{-2, 11, -4, 13, -5, 2}));
 		System.out.println(maximumSubsequenceSum2(new int[]{-2, 11, -4, 13, -5, 2}));
 		System.out.println(2*2*2*2*2*2*2*2*2*2*2*2*2*2*2*2);

 	}0

 	public static int maximumSubsequenceSum(int[] arr){
 		int maxSum=0;
 		int start, end;
 		
 		for(int i=0; i<arr.length; i++){
 			for(int j=i; j<arr.length; j++){
 				int startMax=0;
 				for(int k=i; k<=j; k++){
 					startMax+=arr[k];
 					//System.out.println("i: "+i+ " j: "+j+ " startMax: "+startMax);

 					if(startMax>maxSum){
 					maxSum=startMax;
 					start=i;
 					end=j;
 					//int[] sol={maxSum, start, end};
 					//System.out.println(maxSum);
 					}
 				}
 				
 			}
 			
 		}
 		return maxSum;
 	}

 	/* improved complexity */
 	
 	public static int maximumSubsequenceSum2(int[] arr){
 		int seqSum=0, loopSum=0;
 		int start,end;
		//String name="ankit", surname="sah";

 		for(int i=0; i<arr.length; i++){
 			loopSum=0;
 			for(int j=i; j<arr.length; j++){
 				loopSum+=arr[j];

 				if(loopSum>seqSum){
 					seqSum=loopSum;
 				 	start=i;
 				 	end=j;
 				}
			}
			
 		}
		//System.out.println(surname);
 		return seqSum;
 	}
 	


 }