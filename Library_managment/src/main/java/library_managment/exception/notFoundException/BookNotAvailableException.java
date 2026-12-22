package library_managment.exception.notFoundException;

public class BookNotAvailableException extends  RuntimeException {
public BookNotAvailableException(String message){
    super(message);
}
}
