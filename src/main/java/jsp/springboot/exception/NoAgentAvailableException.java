package jsp.springboot.exception;

public class NoAgentAvailableException extends RuntimeException {
	public NoAgentAvailableException(String msg) {
		super(msg);
	}

}
