import java.util.*;

class LeetCodeQuestions{
	public static void main(String[] args){
		//System.out.println(longestCommonPrefix(new String[] {"Ankit", "Abhi"}));
		//String name=" ";
		//System.out.println(Integer.MAX_VALUE);
        //System.out.println(addBinary("1", "0"));
        //ArrayList<Integer> list=new ArrayList<>();
        ////list.add(5);
        //System.out.println(list);
        //Stack<Integer> stack=new Stack<>();
        //stack.push(4);
        //stack.push(3);
        //System.out.println(stack.contains(4));
        //System.out.println(missingNumber(new int[]{1,2,3,4}));
        //System.out.println(Arrays.toString(sort0s1s2s(new int[] {1,0,2,2,1,1,0,0,2,2})));
        System.out.println(Arrays.toString(sort0s1s2s(new int[] {2, 2, 1,0,1})));

	}
    public static int[] sort0s1s2s(int[] arr){
        int i=0;
        int zeros=-1;
        int j=arr.length-1;
        int twos=arr.length;
        int count1=0;
        
        while(zeros+count1<twos){
            if(arr[i]==0){
                swap(arr,i,++zeros);
                zeros++;
                i++;
            }if(arr[j]==2){
                swap(arr, j,--twos);
                twos--;
                --j;
            }
            if(arr[i]==1 ||arr[j]==1){
                if(arr[i]==1 && i<=j){
                    count1++;
                }else if(arr[j]==1 && j>i){
                    count1++;
                }
            }
        }
        return arr;
    }

    private static void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }


    public static int missingNumber(int arr[]) {
        // code here
        for(int i=1; i<=arr.length+1; i++){
            int j=0;
            while(j<arr.length){
                if(arr[j]==i){
                    break;
                }
                if(j==arr.length-1 && arr[j]!=i){
                    return i;
                }
                j++;
            }
        }
        return -1;
    }

    public static String addBinary(String a, String b) {
        int aInt=Integer.parseInt(a);
        int bInt=Integer.parseInt(b);
        int carry=0;

        String ans="";

        while(aInt!=0 || bInt!=0 || carry!=0){
            int temp=(aInt%10)+(bInt%10)+carry;
            if(temp==2){
                carry=1;
                temp=0;
            }else if(temp==3){
                carry=1;
                temp=1;
            }else{
                carry=0;
            }
            ans+=temp+"";
            aInt=aInt%10;
            bInt=bInt%10;
        }

        char[] ansArr=new char[ans.length()-1];
        for(int i=ans.length()-1; i>=0; i--){
            ansArr[i]=ans.charAt(i);
        }

        for(int i=0; i<ansArr.length; i++){
            ans+=ansArr[i]+"";
        }
        return ans;
    }

	public static String longestCommonPrefix(String[] strs) {
        String s=strs[0];
        if(strs.length==1){
            return s;
        }
        for(int i=1; i<strs.length; i++){
            int len=Math.min(s.length(), strs[i].length());
            int index=-1;
            for(int j=0; j<len; j++){
                if((strs[i].charAt(j)+"").equals(s.charAt(j)+"")){
                    ++index;
                }else{
                    s=s.substring(0,index+1);
                    break;
                }    
            }
            if(index==-1){
                return "";
            }
            s=s.substring(0,index+1);
            
        }
        return s;
    }
}