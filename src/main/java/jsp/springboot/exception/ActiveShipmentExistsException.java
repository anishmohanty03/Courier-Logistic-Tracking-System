package jsp.springboot.exception;

public class ActiveShipmentExistsException extends RuntimeException {
	public ActiveShipmentExistsException(String msg){
		super(msg);
	}

}
