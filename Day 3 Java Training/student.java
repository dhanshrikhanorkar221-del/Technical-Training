 class student {
    int sid;
    String name;
    public student(){
        System.out.println("Default constructor");
        name="Sam";
        sid=101;
    }
    public void show(){
        System.out.println("name="+name);
         System.out.println("name="+name);
    }
    
}
class Move{
    public static void main (String[] args){
        student s=new student ();
        s.show();
    }

}
