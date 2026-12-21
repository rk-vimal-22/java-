import java.util.*;
public class arraysthree{
    public static void main(String [] vimalrk){

  int arr[] = new int[]{1,2,3,2,1};
  int flag = 0;
   int l=0;
 int r=arr.length-1;
  while(l<r){
    if(arr[l]!=arr[r]){
        flag=1;
        break;
    }

    l+=1;
    r=r-1;
  }

  if(flag==1){
    System.out.println("not a palindrome");
  }else{
    System.out.println("palindrome");
  }
    }
}