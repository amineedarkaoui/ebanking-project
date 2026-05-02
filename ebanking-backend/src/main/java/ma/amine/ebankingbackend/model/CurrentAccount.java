package ma.amine.ebankingbackend.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@DiscriminatorValue("CA")
@EqualsAndHashCode(callSuper = false)
public class CurrentAccount extends BankAccount {
	private double overDraft;

	@Builder
	public CurrentAccount(Long id,
						double balance,
						String currency,
						AccountStatus status,
						LocalDateTime createdDate,
						Customer customer,
						double overDraft) {
		super(id, balance, currency, status, createdDate, customer);
		this.overDraft = overDraft;
	}
}
