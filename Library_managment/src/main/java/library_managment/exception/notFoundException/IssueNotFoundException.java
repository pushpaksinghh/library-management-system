package library_managment.exception.notFoundException;

public class IssueNotFoundException extends  RuntimeException{
    public IssueNotFoundException(String message){
        super(message);
    }
}
