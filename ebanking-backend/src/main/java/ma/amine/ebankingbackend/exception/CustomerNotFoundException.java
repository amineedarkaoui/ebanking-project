package ma.amine.ebankingbackend.exception;

import org.springframework.http.HttpStatus;

public class CustomerNotFoundException extends EBankingException {
	public CustomerNotFoundException(String message) {
		super(message, HttpStatus.NOT_FOUND);
	}
}
