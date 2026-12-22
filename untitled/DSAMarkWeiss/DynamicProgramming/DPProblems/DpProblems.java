import java.lang.Math;

class DpProblems{
	public static void main(String[] args){
		//System.out.println(countNumberOfWaysToReachTop(4,0));	
		//System.out.println(frogJump(5,new int[]{30,10,60,10,60,50}));	
		System.out.println(frogJumpWithKSteps(5, new int[]{30,10,60,10,60,50}));

	}
	public static int frogJumpWithKSteps(int n, int[] energy){
		if(n==0){
			return 0;
		}
		int ans=Integer.MAX_VALUE;
		for(int i=1; i<energy.length; i++){
			if(n-i>=0){
				ans=Math.min(ans, frogJumpWithKSteps(n-i, energy)+Math.abs(energy[n]-energy[n-i]));
			}
		}
		return ans;
	}

	public static int frogJump(int n, int[] energy){
		if(n==0){
			return 0;
		}
		int firstJump=frogJump(n-1, energy)+Math.abs(energy[n]-energy[n-1]);
		int secondJump=0;
		if(n>=2){
			secondJump=frogJump(n-2, energy)+Math.abs(energy[n]-energy[n-2]);
		}
		return(Math.min(firstJump, secondJump));
	}




	public static int countNumberOfWaysToReachTop(int n, int count){
		if(n==0){
			return 1;
		}
		if(n<0){
			return 0;
		}
		int first=countNumberOfWaysToReachTop(n-1, count);
		int second=countNumberOfWaysToReachTop(n-2,count);
		return first+second;
	}

	public static int rodCutting(int currLength, int length, int[] price, int maxRev){
		if(currLength==length+1){
			return maxRev;
		}
		int full=price[currLength];
		int pieces=rodCutting(currLength, length-currLength, price, maxRev);
		return rodCutting(currLength+1, length, price, Math.max(full, pieces));


	}
}