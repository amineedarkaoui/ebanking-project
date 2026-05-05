package ma.amine.ebankingbackend.service;

import java.util.List;

import ma.amine.ebankingbackend.dto.AccountHistoryDTO;
import ma.amine.ebankingbackend.dto.AccountOperationDTO;
import ma.amine.ebankingbackend.dto.BankAccountDTO;
import ma.amine.ebankingbackend.dto.CurrentBankAccountDTO;
import ma.amine.ebankingbackend.dto.CustomerDTO;
import ma.amine.ebankingbackend.dto.SavingBankAccountDTO;
import ma.amine.ebankingbackend.exception.BalanceNotSufficientException;
import ma.amine.ebankingbackend.exception.BankAccountNotFoundException;
import ma.amine.ebankingbackend.exception.CustomerNotFoundException;

public interface BankAccountService {
	CustomerDTO saveCustomer(CustomerDTO customerDTO);
	CurrentBankAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException;
	SavingBankAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException;
	List<CustomerDTO> listCustomers();
	BankAccountDTO getBankAccount(String accountId) throws BankAccountNotFoundException;
	void debit(String accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException;
	void credit(String accountId, double amount, String description) throws BankAccountNotFoundException;
	void transfer(String accountIdSource, String accountIdDestination, double amount) throws BankAccountNotFoundException, BalanceNotSufficientException;

	List<BankAccountDTO> bankAccountList();

	CustomerDTO getCustomer(Long customerId) throws CustomerNotFoundException;

	CustomerDTO updateCustomer(CustomerDTO customerDTO);

	void deleteCustomer(Long customerId);

	List<AccountOperationDTO> accountHistory(String accountId);

	AccountHistoryDTO getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException;

	List<CustomerDTO> searchCustomers(String keyword);
}
