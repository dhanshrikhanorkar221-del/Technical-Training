// remove duplicate from string
import java.util.*;
public class Duplicate {
    public static void main (String[] args){
        Scanner sc= new Scanner (System.in);
        String str=sc.nextLine();
        char ch[]=str.toCharArray();
        LinkedHashSet<Character> h=new LinkedHashSet<Character>();
        for(int i=0;i<ch.length;i++){
          h.add(ch[i]);  
        }
        for(char c:h){
            System.out.println(c);
        }
      
        

    }

    
}
