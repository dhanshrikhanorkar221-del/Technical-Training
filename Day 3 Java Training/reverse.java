public class reverse {
    public static void main (String [] args){
        String s="ashish";
        char ch[]=s.toCharArray();
        String res="";
        for (int i=0;i<s.length();i++){
            res=ch[i]+res;
        }
        System.out.println("Reverse string is:"+res);
    }
    
}
