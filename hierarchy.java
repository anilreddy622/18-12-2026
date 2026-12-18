package svpe;

class Animal {
	int a=10;
	void display() {
		System.out.println("Animals");
	}
}
class Dog extends Animal{
	int b=20;
	void show() {
		System.out.println("Dog is shouting");
	}
}
class Cat extends Animal{
	int c=30;
	void run() {
		System.out.println("Cat is swimming");
	}
}
class main() {
	public static void main(String[] args) {
		Dog d= new Dog();
		d.show();
		Cat c= new Cat();
		c.run();
		
	}
	
}


