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
class singleinheritance{
    public static void main (String[] args){
        B obj=new B();
        obj.showA();
        obj.showB();
    }
}