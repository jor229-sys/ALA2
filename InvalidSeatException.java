public class InvalidSeatException extends Exception{

/**
* Default constructor
*/
    public InvalidSeatException(){
        super("Invalid Seat Number.");
        }

    public InvalidSeatException(String message){
        super(message);
    }

}