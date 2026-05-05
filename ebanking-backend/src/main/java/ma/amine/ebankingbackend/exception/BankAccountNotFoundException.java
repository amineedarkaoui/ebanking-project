package ma.amine.ebankingbackend.exception;

import org.springframework.http.HttpStatus;

public class BankAccountNotFoundException extends EBankingException {
	public BankAccountNotFoundException(String message) {
		super(message, HttpStatus.NOT_FOUND);
	}
}
