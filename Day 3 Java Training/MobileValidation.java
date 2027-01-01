import java.util.Scanner;
    class MobileValidation{
        public static void main (String[] args){
            Scanner sc=new Scanner(System.in);
            String num=sc.nextLine();
            if(num.length()==10&&num.matches("[0-9]+")&&(num.charAt(0)=='6'||num.charAt(0)=='7'||num.charAt(0)=='8'||num.charAt(0)=='9')){
                System.out.println("Valid");
            }else{
                System.out.println("Invalid");
            }
            
        }
    }
