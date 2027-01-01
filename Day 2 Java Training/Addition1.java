//function without parameter and no return values
import java.util.Scanner;
    class Addition1 {
    public void add(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a values");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int res=a+b;
        System.out.println("Result="+res);
    }
    public static void main (String[] args){
        Addition1 m=new Addition1();
        m.add();
    }
    
}
