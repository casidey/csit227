package erorr_handling;

public class Developer extends Employee{
    private Manager projectManager;

    public Developer(String name, int age, double salary){
        super(name, age, salary);
        projectManager = null;
    }

    public Manager getManager(){
        return projectManager;

    }


    public void setManager(Manager projectManager){
        this.projectManager = projectManager;
    }

    @Override
    public void doSomething() {
        System.out.println("I am doing something.");
    }

    public void Work(){
        System.out.println("I am typing.");
    }
}
