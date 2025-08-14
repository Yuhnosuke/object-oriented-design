package com.bank.bank;

import java.util.ArrayList;
import java.util.List;

public class BankBranch {
  private String address;
  private int cashOnHand;
  private BankSystem bankSystem;
  private List<BankTeller> bankTellers;

  public BankBranch(String address, int cashOnHand, BankSystem bankSystem) {
    this.address = address;
    this.cashOnHand = cashOnHand;
    this.bankSystem = bankSystem;
    this.bankTellers = new ArrayList<>();
  }

  public void addBankTeller(BankTeller bankTeller) {
    bankTellers.add(bankTeller);
  }

  private BankTeller getAvailableBankTeller() {
    int index = (int) Math.round(Math.random() * (bankTellers.size() - 1));
    return bankTellers.get(index);
  }

  private boolean doesBankTellerExist() {
    return this.bankTellers.size() == 0;
  }

  public int openAccount(String customerName) {
    if (doesBankTellerExist()) {
      throw new Error("Branch does not have any teller");
    }

    BankTeller bankTeller = getAvailableBankTeller();
    return bankSystem.openAccount(customerName, bankTeller.getId());
  }

  public void deposit(int customerId, int amount) {
    if (doesBankTellerExist()) {
      throw new Error("Branch does not have any teller");
    }

    BankTeller bankTeller = getAvailableBankTeller();
    bankSystem.deposit(customerId, bankTeller.getId(), amount);
  }

  public void withdraw(int customerId, int amount) {
    if (amount > cashOnHand) {
      throw new Error("Branch does not have enough cash");
    }
    if (bankTellers.size() == 0) {
      throw new Error("Branch does not have any tellers");
    }
    cashOnHand -= amount;
    BankTeller teller = getAvailableBankTeller();
    bankSystem.withdraw(customerId, teller.getId(), amount);
  }

  public int collectCash(double ratio) {
    int cashToCollect = (int) Math.round(cashOnHand * ratio);
    cashOnHand -= cashToCollect;
    return cashToCollect;
  }

  public void provideCash(int amount) {
    cashOnHand += amount;
  }

}
