public class stringbasic{
    public static void main(String[] args){
        String str="java";
        System.out.println(str);

        String str1=new String ("Javacode");
        System.out.println(str1);

        char[] ch={'h','e','l','p'};
        String str2=new String(ch);
        System.out.println(str2);

        char[] ch1={'d','i','v','i','d','e','l','r'};
        String str3=new String(ch1,1,5);
        System.out.println(str3);

        byte[] b={65,66,67,68,69};
        String str4=new String(b);
        System.out.println(str4);

    }
}