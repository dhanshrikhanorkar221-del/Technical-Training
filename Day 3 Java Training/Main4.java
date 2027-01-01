interface I1{
  void m1();
  void m2();
  void m3();
}
class ABC implements I1{
    public void m1(){
        System.out.println("m1 implementation");
    }
    public void m2(){
        System.out.println("m2 implementation");
    }
    public void m3(){
        System.out.println("m3 implementation");
    }
}
class Main4{
    public static void main (String[] args){
        ABC obj=new ABC();
        obj.m1();
        obj.m2();
        obj.m3();

    }
}