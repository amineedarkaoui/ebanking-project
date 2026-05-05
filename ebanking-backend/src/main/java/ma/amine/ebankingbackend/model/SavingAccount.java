package ma.amine.ebankingbackend.model;

import java.time.LocalDateTime;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ma.amine.ebankingbackend.model.enums.AccountStatus;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@DiscriminatorValue("SA")
@EqualsAndHashCode(callSuper = false)
public class SavingAccount extends BankAccount {
	private double interestRate;

	@Builder
	public SavingAccount(Long id,
						double balance,
						String currency,
						AccountStatus status,
						LocalDateTime createdDate,
						Customer customer,
						double interestRate) {
		super(id, balance, currency, status, createdDate, customer);
		this.interestRate = interestRate;
	}
}
