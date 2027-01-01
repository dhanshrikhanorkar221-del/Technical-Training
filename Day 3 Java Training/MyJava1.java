abstract class Test{
	abstract void m1();
	abstract void m2();
	abstract void m3();
	void m4(){
	System.out.println("m4 method");
	}
}
abstract class Test1 extends Test{
	void m1 (){
	System.out.println("m1 method");
	}}
abstract class Test2 extends Test1{
	void m2(){
	System.out.println("m2 method");
	}
}	
class MyJava1 extends Test2{
void m3(){
	System.out.println("m3 method");
}
	public static void main (String[] args){
	MyJava1 j=new MyJava1();
	j.m1();
	j.m2();
	j.m3();
	j.m4();

	}
}
