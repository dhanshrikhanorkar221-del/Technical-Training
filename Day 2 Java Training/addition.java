import java.util.Scanner;
    class Addition {
    public void add(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a values");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int res=a+b;
        System.out.println("Result="+res);
    }
    public static void main (String[] args){
        Addition m=new Addition;
        m.add();
    }
    
}
