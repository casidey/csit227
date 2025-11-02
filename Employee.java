package erorr_handling;

public class Employee extends Person{
    private double salary;

    public Employee(String name, int age, double salary){
        super(name, age);
        this.salary = salary;
    }

    @Override
    public void doSomething() {
        System.out.println("Doing something");
    }

    public void birthday(){
        setAge(getAge() + 1);
        System.out.println("Happy Birthday " + getName() + "!!!");

    }
}
