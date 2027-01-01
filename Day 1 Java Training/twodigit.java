public class twodigit {
    public static void main (String[] args){
        int num=45;
        // it is for last digit
        int n1=num%10;
        // it is for first digit
        int n2=num/10;
        int res=n1+n2;
        System.out.println("Result is:"+res);
    }
    
}
