package ma.amine.ebankingbackend.exception;

import org.springframework.http.HttpStatus;

public class BalanceNotSufficientException extends EBankingException {
	public BalanceNotSufficientException(String message) {
		super(message, HttpStatus.BAD_REQUEST);
	}
}
