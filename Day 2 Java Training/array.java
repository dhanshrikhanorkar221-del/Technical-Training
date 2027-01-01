import java.util.Scanner;
public class array {
    public static void main (String[] args){
        int arr[]=new int[5];
        int sum=0;
        Scanner sc=new Scanner (System.in);
         System.out.println("enter arr size");
        int n=sc.nextInt();
        System.out.println("enter arr elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
        }
         System.out.println("sum of arr elements"+sum);
    }
    
}
