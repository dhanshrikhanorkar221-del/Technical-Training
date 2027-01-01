public class armstrong {
    public static void main (String[] args){
        for (int i=0;i<=10000;i++){
        int num=i;
        int original=num;
        int count=0;
        while(num>0){
            num=num/10;
            count++;
        }
        // System.out.println(count);
        num=original;
        int sum=0;
        while(num>0){
            int digit=num%10;
            sum=sum+(int)Math.pow(digit,count);//it is by default is double
            num=num/10;
        }
        if(sum==original){
             System.out.println("armstrong"+i);
        }
    }

    }
    
}
