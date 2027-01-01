class Animal{
    int speed=60;
    public void bike(){
        System.out.println("Splender+");
    }

}
class Dog extends Animal{
    int speed=80;
    public void bike(){
        System.out.println("HB"+super.speed);
    }
}
class Main2{
    public static void main (String[] args){
        Dog  c=new Dog();
        c.bike();
    }
}