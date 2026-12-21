import java.util.*;
public class arraystwo{
    public static void main(String rk[]){
        Scanner sc = new Scanner(System.in);
        int n,i;
        int arr[]= new int[]{1,2,3,2,1};
        int arr1[]= new int[arr.length];

        for(i=arr.length-1;i>=0;i--){
            arr1[i]=arr[i];
        }
        System.out.println( Arrays.toString(arr1));

    if(Arrays.toString(arr).equals(Arrays.toString(arr1))){
        System.out.println("palindrome");
    }else{
        System.out.println("not a palindrome");
    }
        
    }
}