public class BinarySearch {
    public static void main(String[] args) {
        //int[] a= {190, 195, 198, 204};
        //int b=binarySearch(a, 205);
        //System.out.println(b);
        for(int i=3; i%2==0 && i<10; i++){
            System.out.println(i);
        }
    }


    public static int binarySearch(int[] arr, int target){
        int start=0;
        int end=arr.length-1;
        //System.out.println(Arrays.toString(arr));

        while(start<=end){
            int mid=(start+end)/2;
            if(arr[mid]==target){
                System.out.print(arr[mid]);
                return mid;
            }

            else if(target>arr[mid]){
                start=mid+1;
                System.out.println("start: "+start+" end: "+ end);
            }

            else{
                end=mid-1;
                System.out.println("start: "+start+" end: "+ end);
            }

        }
        System.out.println("==>");

        return arr[end];
    }
}

//No : 5172526826952967 6/26 529