class A{
    public static void showA(){
        System.out.println("class A");
    }

}
class B extends A{
    public void showB(){
        System.out.println("class B");
    }
}
class C extends B{
    public void showB(){
        System.out.println("class C");
    }
}

class multilevel{
    public static void main (String[] args){
        C obj=new C();
        obj.showA();
        obj.showB();
        obj.showC();
    }
}





































class multilevel {

    
}
