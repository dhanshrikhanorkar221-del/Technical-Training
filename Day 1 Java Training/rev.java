public class rev {
public static void main (String[] args){
    int num=12345;
    int n1=num%10;
    num=num/10;
    int n2=num%10;
    num=num/10;
    int n3=num%10;
    num=num/10;
    int n4=num%10;
    num=num/10;
    int n5=num%10;
    num=num/10;
    int res=n1*10000+n2*1000+n3*100+n4*10+n5*1;
    System.out.println(res);
}
    
}


