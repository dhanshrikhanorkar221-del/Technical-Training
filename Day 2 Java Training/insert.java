import java.util.Scanner;
public class insert {
    public static void main (String[] args){
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int arr[]=new int[n+1];
        System.out.println("Enter array element");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter key:");
        int key=sc.nextInt();
        System.out.println("enter a location");
        int loc=sc.nextInt();
        for(int i=n;i>=loc;i--){
            arr[i]=arr[i-1];
        }
        arr[loc]=key;
        System.out.println();
        for (int i=0;i<=n;i++){
            System.out.print(arr[i]+" ");
        }
    }


    
}
