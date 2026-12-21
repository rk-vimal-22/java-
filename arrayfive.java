public class arrayfive{
    public static void main(String[] args){
        int n=Integer.MIN_VALUE;
        int m =Integer.MAX_VALUE;
int[] arr= new int[]{-1,1,-99,-12233};
// int i;
for(int i:arr){
    if(i>n){
        n=i;
    }
}
for(int i:arr){
    if(i<m){
        m=i;
    }
}
System.out.println("the maximum value is "+n);
System.out.println("the minimum value is "+m);

    }
}