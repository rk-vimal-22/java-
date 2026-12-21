import java.util.*;
public class arrayfour{
    public static void main(String [] array){
       
        int arr[] = new int[] {1,2,3,4,5,6};
         int max=arr[0];
        int min=arr[0];


        int i;
        System.out.println("min elements:");
        for(i=0;i<=arr.length-1;i++){
            if(max>arr[i]){
                max=arr[i];
            }
        }
System.out.println(max);


 System.out.println("max elements:");
        for(i=0;i<=arr.length-1;i++){
            if(min<arr[i]){
                min=arr[i];
            }
        }
System.out.println(min);

    }
}