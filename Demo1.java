package svpe;

/*public class Demo1 {
 static void display() {
	System.out.println("welcome to methods");
}
public static void main(String[]args) {
	display();
  }
}*/
/*public class Demo1 {
	static void display(int a,int b) {
		int sum=a+b;
		System.out.println(sum);
	}
	public static void main(String[] args) {
		display(10,20);
	}
}*/
/*class A{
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
}*/
 /*class Animal {
		void sound() {
			System.out.println("animal makes sound");
		}
		}
 class Dog extends Animal{
	 void sound() {
		 System.out.println("Dog barks");
	 }
 }
 class Cat extends Animal{
	 void sound() {
		 System.out.println("Cat meows");
	 }
 }
 public class Demo1{
	 public static void main(String[]args) {
		 Animal a;
		 a=new Dog();
		 a.sound();
		 a=new Cat();
		 a.sound();
	 }
 }*/
/*abstract class Animal{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}

class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}
public class Demo1{
	public static void main(String[]args) {
		Dog a=new Dog();
		a.sound();
		Cat c=new Cat();
		c.sound();
	}
}*/
/*interface Animal{
	void sound();
	void eat();
}
class Dog implements Animal{
	public void sound() {
		System.out.println("dog barks");
	}
	public void eat() {
		System.out.println("dog eats biriyani");
	}
}
public class Demo1{
	public static void main(String[]args) {
		Dog d=new Dog();
		d.sound();
		d.eat();
	}
}*/
/*import java.util.ArrayList;
public class Demo1{
	public static void main(String[]args) {
		ArrayList<Integer> number=new ArrayList<>();
		number.add(10);
		number.add(20);
		number.add(30);
	}
}*/
/*import java.util.*;
public class Demo1{
	public static void main(String[]args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Anil");
		s.add("kiran");
		s.add("pradeep");
		s.add("yaswanth");
		s.add("Ashok");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1, "kiran");
		System.out.println("students"+s);
		s.remove("Ashok");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("is Anil present"+s.contains("Anil"));
	}
}*/
/*import java.util.*;
public class Demo1{
	public static void main(String[]args) {
		Set<String> name=new HashSet<>();
		name.add("dog");
		name.add("cat");
		name.add("pig");
		System.out.println(name);
		System.out.println(name.contains("dog"));
		name.remove("dog");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}
}*/
import java.util.*;
public class Demo1{
	public static void main(String[]args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"pradeep");
		s.put(102,"kiran");
		s.put(103,"Anil");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Anil"));
		System.out.println(s.size());
		s.remove("pradeep");
		System.out.println(s);
	}
}