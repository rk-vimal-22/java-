import java.util.*;
public class arraysone{
    public  static void main(String[] vimal){
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("enter the number of elements:");
        n=sc.nextInt();
        int [] rk= new int[n];
                                                                                   int add;
                                                                                   System.out.println("enter the elements :");
                                                                                   for(int i=0;i<n;i++){
                                                                                       add = sc.nextInt();
                                                                                      rk[i]=add;
                                                                                   }
    System.out.println("array elements are:");
    for(int i=0;i<rk.length;i++){
        System.out.println(rk[i]);
    }
        System.out.println(Arrays.toString(rk));
    
    int sum=0;
    for(int i=0;i<rk.length;i+=1){
        sum+=rk[i];
    }
    System.out.println("the sum of the array elements is :"+sum);
    
    
    
    
    }
}