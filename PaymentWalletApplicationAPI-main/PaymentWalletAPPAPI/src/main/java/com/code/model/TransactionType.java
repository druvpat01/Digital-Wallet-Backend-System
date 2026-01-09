/*
	Enum Class - defines the transaction types for the transactionType field of BillPayment entity
 */
package com.code.model;

public enum TransactionType {

	WALLET_TO_WALLET,
	WALLET_TO_BANK,
	BANK_TO_WALLET,
	UPI_PAYMENT,
	DEBITCART_PAYMENT,
	CREDITCARD_PAYMENT,
	INTERNET_BANKING,
	PAY_ON_RENT,
	AUTO_PAY;

}
