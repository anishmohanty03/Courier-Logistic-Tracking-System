package jsp.springboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import jsp.springboot.DTO.ResponseStructure;
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	@ExceptionHandler(IdNotFoundException.class)
	ResponseEntity<ResponseStructure<String>> handleIdNotFoundException(){
		ResponseStructure<String> res=new ResponseStructure<>();
		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage("Provide a valid Id");
		res.setData("Id Not Found");
		return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(NoRecordFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handleNoRecordFoundException(){
		ResponseStructure<String> res=new ResponseStructure<>();
		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage("No Record Found");
		res.setData("Not Found");
		return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ActiveShipmentExistsException.class)
	public ResponseEntity<ResponseStructure<String>> handleActiveShipmentExistsException(){
		ResponseStructure<String> res=new ResponseStructure<>();
		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage("Customer cannot be deleted because of active shipment exists");
		res.setData("Not Found");
		return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(NoAgentAvailableException.class)
	public ResponseEntity<ResponseStructure<String>> NoAgentAvailableException(){
		ResponseStructure<String> res=new ResponseStructure<>();
		res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage("Delivery Agent is Not Available");
		res.setData("Agent Not Found");
		return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
	}

}
