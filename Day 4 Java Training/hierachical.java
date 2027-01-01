class D{
    public static void showD(){
        System.out.println("class D");
    }

}
class A extends D{
    public void showA(){
        System.out.println("class B");
    }
}
class B extends D{
    public void showB(){
        System.out.println("class B");
    }
}

class hierachy{
    public static void main (String[] args){
        B obj=new B();
        obj.showB();
        obj.showD();
       A obj1=new A();
       obj1.show();
        obj1.show();
    }
}
       





































