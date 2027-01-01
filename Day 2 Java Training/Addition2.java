//function with parameter with no return  values
import java.util.Scanner;
    class Addition2 {
    public void add(int x,int y){
        int res=x+y;
        System.out.println("res="+res);
    }
    public static void main (String[] args){
        Addition2 m=new Addition2();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a values");
        int a=sc.nextInt();
        int b=sc.nextInt();
        m.add(a,b);
    }
    
}
