package csit227;

public class Developer extends Employee{
    private Manager projectManager;

    public Developer(String name, int age, double salary){
        super(name, age, salary);
        projectManager = null;
    }

    public Manager getManager(){
        return projectManager;
    }

    public void assignPM(Manager manager){
        if(projectManager == null){
            projectManager = manager;
        }
        else{
            System.out.println("Already has Manager!!!");
        }
    }

    public void removePM(){
        projectManager = null;
    }

    @Override
    public void doSomething() {
        System.out.println("I am doing something.");
    }

    public void Work(){
        System.out.println("I am typing.");
    }
}
