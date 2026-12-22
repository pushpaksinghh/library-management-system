package library_managment.exception.alreadyException;

public class CategoryAlreadyExistsException extends RuntimeException{
    CategoryAlreadyExistsException(String message){
        super(message);
    }
}
