package ma.amine.ebankingbackend.exception;

import org.springframework.http.HttpStatus;

public class EBankingException extends Exception {
	private HttpStatus status;

	public EBankingException(String message, HttpStatus status) {
		super(message);
		this.status = status;
	}

	public HttpStatus getStatus() {
		return status;
	}
}
