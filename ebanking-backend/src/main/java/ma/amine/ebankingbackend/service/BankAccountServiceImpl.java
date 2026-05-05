package ma.amine.ebankingbackend.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import ma.amine.ebankingbackend.dto.*;
import ma.amine.ebankingbackend.exception.BalanceNotSufficientException;
import ma.amine.ebankingbackend.exception.BankAccountNotFoundException;
import ma.amine.ebankingbackend.exception.CustomerNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BankAccountServiceImpl implements BankAccountService {
    @Override
    public CustomerDTO saveCustomer(CustomerDTO customerDTO) {
        return null;
    }

    @Override
    public CurrentBankAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws CustomerNotFoundException {
        return null;
    }

    @Override
    public SavingBankAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws CustomerNotFoundException {
        return null;
    }

    @Override
    public List<CustomerDTO> listCustomers() {
        return List.of();
    }

    @Override
    public BankAccountDTO getBankAccount(String accountId) throws BankAccountNotFoundException {
        return null;
    }

    @Override
    public void debit(String accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException {

    }

    @Override
    public void credit(String accountId, double amount, String description) throws BankAccountNotFoundException {

    }

    @Override
    public void transfer(String accountIdSource, String accountIdDestination, double amount) throws BankAccountNotFoundException, BalanceNotSufficientException {

    }

    @Override
    public List<BankAccountDTO> bankAccountList() {
        return List.of();
    }

    @Override
    public CustomerDTO getCustomer(Long customerId) throws CustomerNotFoundException {
        return null;
    }

    @Override
    public CustomerDTO updateCustomer(CustomerDTO customerDTO) {
        return null;
    }

    @Override
    public void deleteCustomer(Long customerId) {

    }

    @Override
    public List<AccountOperationDTO> accountHistory(String accountId) {
        return List.of();
    }

    @Override
    public AccountHistoryDTO getAccountHistory(String accountId, int page, int size) throws BankAccountNotFoundException {
        return null;
    }

    @Override
    public List<CustomerDTO> searchCustomers(String keyword) {
        return List.of();
    }
}
