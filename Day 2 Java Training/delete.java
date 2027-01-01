import java.util.Scanner;
public class delete {
    public static void main (String[] args){
        Scanner sc=new Scanner (System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    int loc=sc.nextInt();
    for(int i=loc+1;i<n;i++){
        arr[i-1]=arr[i];
    }
    --n;
    for(int i=0;i<n;i++){
        System.out.println(arr[i]+" ");
    }
    
}
}