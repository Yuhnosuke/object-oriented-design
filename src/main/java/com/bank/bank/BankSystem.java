package com.bank.bank;

import java.util.ArrayList;
import java.util.List;

import com.bank.transaction.Deposit;
import com.bank.transaction.OpenAccount;
import com.bank.transaction.Transaction;
import com.bank.transaction.Withdrawal;

public class BankSystem {
  private List<BankAccount> accounts;
  private List<Transaction> transactions;

  public BankSystem(ArrayList<BankAccount> accounts, ArrayList<Transaction> transactions) {
    this.accounts = accounts;
    this.transactions = transactions;
  }

  public List<BankAccount> getAccounts() {
    return accounts;
  }

  public BankAccount getAccount(int customerId) {
    return accounts.get(customerId);
  }

  public List<Transaction> getTransactions() {
    return transactions;
  }

  public int openAccount(String customerName, int tellerId) {
    int customerId = accounts.size();
    BankAccount account = new BankAccount(customerId, customerName, 0);
    accounts.add(account);

    Transaction transaction = new OpenAccount(customerId, tellerId);
    transactions.add(transaction);

    return customerId;
  }

  public void deposit(int customerId, int tellerId, int amount) {
    BankAccount account = this.getAccount(customerId);
    account.deposit(amount);

    Transaction transaction = new Deposit(customerId, tellerId, amount);
    transactions.add(transaction);
  }

  public void withdraw(int customerId, int tellerId, int amount) {
    BankAccount account = this.getAccount(customerId);

    if (amount > account.getBalance()) {
      throw new Error("Insufficient funds");
    }

    account.withdraw(amount);

    Transaction transaction = new Withdrawal(customerId, tellerId, amount);
    transactions.add(transaction);
  }

}
