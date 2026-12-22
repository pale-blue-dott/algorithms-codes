class StriverKnapsack{
	public static void main(String[] args){
		//System.out.println (knapsack(new int[]{3,2,4}, new int[]{30,40,60}, 0, 6));
		//System.out.println(countCoinWays(new int[]{9,6,5,1}, 0, 11));
		//System.out.println(targetSum(new int[]{1,2,3,1}, 0, 3));
		//System.out.println(unboundedKnapsack(new int[]{5,11,13}, new int[]{2,4,6}, 0, 10));
		System.out.println((rodCutting2(new int[]{2,5,7,8,10}, 0, 5))); //[0,1,2,3,4]
	}

	public static int rodCutting2(int[] cost, int i, int length){
		if(length==0){
			return 0;
		}

		int cut=0;
		for(int j=0; j<length; j++){
			cut=Math.max(cut,cost[j]+rodCutting2(cost,i,length-j-1));
		}
		return cut;
	}

	public static int rodCutting(int[] cost, int i, int length){
		if(i==cost.length){
			return 0;
		}
		if(length==0){
			return 0;
		}
		int cut=0;
		if(length>i){
			cut=cost[i]+rodCutting(cost, i, length-i-1);
		}
		
		int dontCut=rodCutting(cost, i+1, length);
		return Math.max(cut, dontCut);
	}


	public static int unboundedKnapsack(int[] value, int[] weight, int i, int fixedWeight){
		if(i==weight.length){
			return 0;
		}
		if(fixedWeight==0){
			return 0;
		}
		int pick=0;
		if(fixedWeight>=weight[i]){
			pick=value[i]+unboundedKnapsack(value, weight, i, fixedWeight-weight[i]);
		}
		int dontPick=unboundedKnapsack(value,weight,i+1,fixedWeight);
		return Math.max(pick, dontPick);
	}

	public static int targetSum(int[] arr, int i, int target){ // clear the concept of this code
		if(arr.length==i){
			return 0;
		}
		int minus=-1*arr[i]+targetSum(arr, i+1, target);
		int plus=arr[i]+targetSum(arr, i+1, target);
		if(minus==target && i==0){
			return target;
		}
		if(plus==target && i==0){
			return target;
		}
		return Integer.MIN_VALUE;
	}



	public static int countCoinWays(int[] coins, int i, int value){
		if(value==0){
			return 1;
		}	

		if(i==coins.length){
			return 0;
		}
		int dontTakeCoin=countCoinWays(coins, i+1, value);
		int takeCoin=0;
		int takeCoinAndMove=0;
		if(coins[i]<=value){
			takeCoin=countCoinWays(coins, i, value-coins[i]);
			//takeCoinAndMove=minimumCoin(coins, i+1, value-coins[i]);
		}
		return takeCoin+dontTakeCoin; //+takeCoinAndMove;
	}




	public static int knapsack(int[] weight, int[] value, int i, int maxWeight){
		if(i>= value.length  || maxWeight==0){
			return 0;
		}
		int steal = Integer.MIN_VALUE;
		if(weight[i]<=maxWeight){
			steal = value[i]+knapsack(weight, value, i+1, maxWeight-weight[i]);
		}
		int dontSteal = 0+knapsack(weight, value, i+1, maxWeight);
	
		
		return Math.max(steal, dontSteal);

	}
}