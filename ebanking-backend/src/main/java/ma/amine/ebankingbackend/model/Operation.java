package ma.amine.ebankingbackend.model;

import java.time.LocalDateTime;

import ma.amine.ebankingbackend.model.enums.OperationType;
import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class Operation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private double amount;

	@Enumerated(EnumType.STRING)
	private OperationType type;

	@CreatedDate
	private LocalDateTime date;

	@ManyToOne
	@JoinColumn(name = "bank_account_id")
	private BankAccount bankAccount;
}
