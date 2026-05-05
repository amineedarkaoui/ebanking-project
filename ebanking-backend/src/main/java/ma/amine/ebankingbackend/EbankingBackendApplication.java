package ma.amine.ebankingbackend;

import java.util.stream.Stream;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import ma.amine.ebankingbackend.model.enums.AccountStatus;
import ma.amine.ebankingbackend.model.CurrentAccount;
import ma.amine.ebankingbackend.model.Customer;
import ma.amine.ebankingbackend.repository.BankAccountRepository;
import ma.amine.ebankingbackend.repository.CustomerRepository;
import ma.amine.ebankingbackend.repository.OperationRepository;

@SpringBootApplication
public class EbankingBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(EbankingBackendApplication.class, args);
	}


	@Bean
	CommandLineRunner start(BankAccountRepository bankAccountRepository,
			CustomerRepository customerRepository,
			OperationRepository operationRepository) {
		return args -> {
			// Initialize data here if needed
			Stream.of("Amine", "Sara", "Yassine").forEach(name -> {
				Customer customer = Customer.builder()
						.name(name)
						.email(name.toLowerCase() + "@example.com")
						.build();
				customerRepository.save(customer);
			});

			customerRepository.findAll().forEach(customer -> {
				bankAccountRepository.save(
						CurrentAccount.builder()
								.balance(Math.random() * 9000 + 1000)
								.currency("MAD")
								.status(AccountStatus.ACTIVATED)
								.customer(customer)
								.overDraft(Math.random() * 1000)
								.build());
			});
		};
	}
}
