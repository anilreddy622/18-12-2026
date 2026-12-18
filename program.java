package svpe;
class A{
	void run() {
		System.out.println("running");
	}
}
class B extends A{
	void stop() {
		System.out.println("stopped");
	}
}
class C extends B{
	void dance() {
		System.out.println("dancing");
	}
}
 public class Demo1{
	public static void main(String[]args) {
		C c=new C();
		c.run();
		c.stop();
		c.dance();
	}
}
