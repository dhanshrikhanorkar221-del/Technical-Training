class Parent{
    int speed=60;
    public void bike(){
        System.out.println("Splender+");
    }

}
class Child extends Parent{
    int speed=80;
    public void bike(){
        System.out.println("HB"+speed);
    }
}
class Main1{
    public static void main (String[] args){
        Child c=new Child();
        c.bike();
    }
}