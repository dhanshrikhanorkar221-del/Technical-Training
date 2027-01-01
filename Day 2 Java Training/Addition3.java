 //function with parameter with return values
import java.util.Scanner;
    class Addition3 {
    public int add(int a,int b){
        int res=a+b;
        return res;
    }
    public static void main (String[] args){
        Addition3 m=new Addition3();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a values");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int res=m.add(a,b);
        System.out.println("res="+res);
    }
    
}
