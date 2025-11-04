package csit227;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        List<Person> persons = new ArrayList<Person>(5);

        String op;

        do{
            System.out.print("Enter OP: ");
            op = sc.nextLine();

            switch(op){
                case "add c":
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    try{
                        if(name == null || name.trim().isEmpty()){
                            throw new InvalidNameException("Name cannot be empty");
                        }
                        if(age < 0){
                            throw new InvalidAgeException("Age cannot be negative : " + age);
                        }
                        persons.add(new Customer(name, age));
                    }catch(InvalidAgeException | InvalidNameException a){
                        System.out.println(a.getMessage());
                    }
                    break;
                case "add e":
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    System.out.print("Enter age: ");
                    age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    try{
                        if(name == null || name.trim().isEmpty()){
                            throw new InvalidNameException("Name cannot be empty");
                        }
                        if(age < 0){
                            throw new InvalidAgeException("Age cannot be negative : " + age);
                        }
                        if(salary < 450){
                            throw new InvalidSalaryException("Salary cannot be below the minimum: " + salary);
                        }
                        persons.add(new Employee(name, age, salary));
                    }catch(InvalidAgeException | InvalidNameException | InvalidSalaryException a){
                        System.out.println(a.getMessage());
                    }

                    break;

                case "add d":
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    System.out.print("Enter age: ");
                    age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter salary: ");
                    salary = sc.nextDouble();
                    sc.nextLine();

                    try{
                        if(name == null || name.trim().isEmpty()){
                            throw new InvalidNameException("Name cannot be empty");
                        }
                        if(age < 0){
                            throw new InvalidAgeException("Age cannot be negative : " + age);
                        }
                        if(salary < 450){
                            throw new InvalidSalaryException("Salary cannot be below the minimum: " + salary);
                        }
                        persons.add(new Developer(name, age, salary));
                    }catch(InvalidAgeException | InvalidNameException | InvalidSalaryException a){
                        System.out.println(a.getMessage());
                    }

                    break;
                case "add m":
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    System.out.print("Enter age: ");
                    age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter salary: ");
                    salary = sc.nextDouble();
                    sc.nextLine();

                    try{
                        if(name == null || name.trim().isEmpty()){
                            throw new InvalidNameException("Name cannot be empty");
                        }
                        if(age < 0){
                            throw new InvalidAgeException("Age cannot be negative : " + age);
                        }
                        if(salary < 450){
                            salary = 450;
                            throw new InvalidSalaryException("Salary cannot be below the minimum: " + salary);
                        }
                        persons.add(new Manager(name, age, salary));
                    }catch(InvalidAgeException | InvalidNameException | InvalidSalaryException a){
                        System.out.println(a.getMessage());
                    }
                    break;

                case "assign pm":
                    System.out.println("Enter developer name: ");
                    String dev = sc.nextLine();
                    System.out.println("Enter Manager name: ");
                    String man = sc.nextLine();


                case "print":
                    for(Person p : persons){
                        System.out.println(p);
                    }
                    break;

                default:
                    System.out.println("Invalid operation");
                    break;
            }


        }while(!op.equals("x") && !op.equals("X"));

    }


}
