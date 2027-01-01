import java.util.Scanner;
public class twodarray {
    public static void main (String[] args){
    Scanner sc=new Scanner (System.in);
    int arr[][]=new int [3][3];
    int i,j;
    System.out.println("enter a 2d array");
    for(i=0;i<3;i++){
        for(j=0;j<3;j++){
            arr[i][j]=sc.nextInt();
        }
    }
    System.out.println("2d array is");
    for(i=0;i<3;i++){
        for(j=0;j<3;j++){
            System.out.print(arr[i][j]+" ");
    }

System.out.println();
    
}
}
}
