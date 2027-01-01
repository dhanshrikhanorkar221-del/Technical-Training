import java.util.*;
public class ListIteratorDemo {
    public static void main (String[] args){
        LinkedList list=new LinkedList();
        list.add("Ajay");
         list.add("Ganesh");
          list.add("Prashant");
           list.add("Dinesh");
           System.out.println(list);
           ListIterator ltr=list.listIterator();
           while(ltr.hasNext()){
            String s=(String)ltr.next();
            if(s.equals("Mohan"))
                ltr.remove();
            else if(s.equals("Naresh"))
                ltr.add("Sagar");
            else if(s.equals("Prashant"))
                ltr.set("Manoj");

           }
           System.out.println(list);
    }
    
}
