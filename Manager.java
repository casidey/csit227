package csit227;

public class Manager extends Employee{

    public Manager(String name, int age, double salary){
        super(name, age, salary);
    }

    public void doSomething() {
        System.out.println("I am doing something.");
    }

    public void Work(){
        System.out.println("I am managing.");
    }

    public void raise(Employee e, double salary){
        if(e == this){
            setSalary(getSalary() + salary);
        }
        else{
            e.setSalary(getSalary() + salary);
            this.setSalary(getSalary() + salary / 2);
        }
    }
}
