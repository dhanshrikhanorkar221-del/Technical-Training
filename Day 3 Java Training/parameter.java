 class parameter {
    
    int sid;
    String name;
    public parameter(int id,String sname){
        System.out.println("Parameterized constructor");
        name=sname;
        sid=id;
    }
    public void show(){
        System.out.println("name="+name);
         System.out.println("sid="+sid);
    }
    
}
class Main{
    public static void main (String[] args){
        parameter s=new parameter (101,"Sagar");
        s.show();
    }

}
    
