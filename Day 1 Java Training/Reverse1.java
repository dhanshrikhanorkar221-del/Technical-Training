public class Reverse1 {
    public static void mian (String[] args){
        int num=123;
        int rev=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
        }
        System.out.println("Reverse number:"+rev);
    }
    
}