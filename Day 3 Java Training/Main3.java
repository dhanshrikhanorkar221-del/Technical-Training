class Machine{
    int speed=60;
    public void bike(){
        System.out.println("Splender+");
    }

}
class Part extends Machine{
    int speed=80;
    public void bike(){
        super.bike();{
            System.out.println("HB"+speed);
        System.out.println("HB"+super.speed);

    }}
}
class Main3{
    public static void main (String[] args){
        Part  c=new Part();
        c.bike();
    }
}