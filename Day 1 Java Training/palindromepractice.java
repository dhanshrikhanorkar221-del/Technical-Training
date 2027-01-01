public class palindromepractice {
    public static void main (String[]args){
    for(int i=1;i<=10000;i++){
     int num=i;
        int original=num;
        int rev=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
    }
    if(original==rev){
        System.out.println("Palindrome"+i);   
    }
}
    }
}
