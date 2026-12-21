public class arraysix{
    public static void main(String[] rk){
        int arr[] = new int[]{20,30,-1,-199,1999};
        int max=Integer.MAX_VALUE;
        int secmax=0;
       int i;
       for(i=0;i<arr.length;i++){
        if(arr[i]>max){
            secmax=max;
            max=arr[i];

        }
       }
       System.out.println(max);

    }
}