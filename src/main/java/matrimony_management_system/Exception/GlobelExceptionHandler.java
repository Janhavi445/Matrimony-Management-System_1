package matrimony_management_system.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import matrimony_management_system.Responce.ErrorResponse;

@RestControllerAdvice
public class GlobelExceptionHandler {

//This Method handle for validation exception 
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handlevalidationException(MethodArgumentNotValidException ex) {
		Map<String, String> error = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
				.forEach(errors -> error.put(errors.getField(), errors.getDefaultMessage()));
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// This Exception Handle Resource Not Found Related
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {

		ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());

		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);

	}

	// This Exception Handle Database Connection Not Found
	@ExceptionHandler(DublicateException.class)
	public ResponseEntity<ErrorResponse> handleDublicate_Exception(DublicateException ex) {

		ErrorResponse error = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);

	}

	// This method handle database exception
	@ExceptionHandler(DataBaseException.class)
	public ResponseEntity<ErrorResponse> handleDatabaseException(DataBaseException ex) {
		ErrorResponse error = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage());
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	// This method id Default PreDefine Exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handlexception(Exception ex) {
		ErrorResponse error = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				"Something Wents Wrong....!");
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);

	}
}
	
