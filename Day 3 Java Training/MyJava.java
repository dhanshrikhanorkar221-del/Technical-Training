abstract class Test{
	abstract void m1();
	void m4(){
		System.out.println("m4 is non abstract method");
	}
}
class MyJava extends Test{
	void m1(){
		System.out.println("m1 is abstract method");
	}
	public static void main (String[] args){
		MyJava j=new MyJava();
		j.m1();
		j.m4();
	}
}
