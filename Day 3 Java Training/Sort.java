import java.util.*;
public class Sort {
public static void main (String[] args){
    int arr[]={34,56,77,89,30,20};
    TreeSet ts=new TreeSet<>();
    for(int a:arr){
        ts.add(a);
    }
    System.out.println(ts);
}
    
}
