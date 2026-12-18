
package svpe;

public class Employee {

    String name;
    int age;
    String college;
    int salary;
    Employee(String name, int age, String college,int salary) {
        this.name=name;
        this.age=age;
        this.college=college;
        this.salary=salary;
    }
    void display() {
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("College:"+college);
        System.out.println("Salary:"+salary);
    }

    public static void main(String[] args) {

        Employee e = new Employee("kiran", 20, "svpp",20000);
        e.display();

        Employee e1 = new Employee("mahi", 21, "svpp",20000);
        e1.display();

        Employee e2 = new Employee("anil", 21, "svpp",50000);
        e2.display();
    }
}
