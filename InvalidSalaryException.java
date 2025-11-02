package erorr_handling;

public class InvalidSalaryException extends Exception{
    public InvalidSalaryException(String message){
        super(message);
    }
}
