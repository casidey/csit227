package erorr_handling;

public class Customer extends Person{
    public Customer(String name, int age){
        super(name, age);
    }

    @Override
    public void doSomething() {
        System.out.println("I am shopping");
    }

    public String speak(Employee e){
        if(super.getAge() > e.getAge() || e instanceof Developer){
            return "Can I see your manager?";
        }
        return "Can you help me?";
    }
}
