package erorr_handling;

public abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age){

        this.age = age;
        this.name = name;
    }

    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }

    public abstract void doSomething();

    public String toString(){
        return name + " " + age;
    }
}
