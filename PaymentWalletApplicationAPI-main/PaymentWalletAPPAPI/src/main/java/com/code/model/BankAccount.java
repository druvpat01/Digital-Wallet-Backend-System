/*
	Database Enitity:	

		BANK ACCOUNT
		----------------------------
		accountNumber 		(Integer) - primary key
		mobileNumber 		(String)
		ifscCode 			(String)
		bankName 			(String)
		bankBalance 		(Double)
		walletId 			(Integer)
		
 */
package com.code.model;

import javax.persistence.Column;	//	Tools for database operations
import javax.annotation.Generated;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.validation.constraints.NotNull;	// tools for data validation
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonIgnore;	// tools for converting data to JSON format

@Entity
public class BankAccount {
	
	@Id	// marks the below as the primary key
	private Integer accountNumber;	// private - the variable is hidden from outside access(securtiy)

	// [6-9]{1} excatly one digit from 6 to 9, [0-9]{9} exactly 9 digits from 0 to 9. Error message 'message' shows if validation fails.
	@NotNull
	@Pattern(regexp="[6-9]{1}[0-9]{9}", message = "Mobile number must have 10 digits mobile Number")
	private String mobileNumber;	// storing in string instead of interger, as mobile no can contain leading zeros	
	
	@NotNull
	private String ifscCode;
	
	@NotNull
	private String bankName;
	
	@NotNull
	private double bankBalance;

	private Integer walletId;
	

	public Integer getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(Integer accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public double getBankBalance() {
		return bankBalance;
	}

	public void setBankBalance(double bankBalance) {
		this.bankBalance = bankBalance;
	}

	public Integer getWalletId() {
		return walletId;
	}

	public void setWalletId(Integer walletId) {
		this.walletId = walletId;
	}

	public BankAccount(Integer accountNumber, String mobileNumber, String ifscCode, String bankName, double bankBalance,
			Integer walletId) {
		super();
		this.accountNumber = accountNumber;
		this.mobileNumber = mobileNumber;
		this.ifscCode = ifscCode;
		this.bankName = bankName;
		this.bankBalance = bankBalance;
		this.walletId = walletId;
	}

	public BankAccount() {
		super();
		// TODO Auto-generated constructor stub
	}
		
}
