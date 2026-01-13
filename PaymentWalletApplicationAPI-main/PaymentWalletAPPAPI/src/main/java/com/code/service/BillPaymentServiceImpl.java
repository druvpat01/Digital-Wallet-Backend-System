package com.code.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.exception.InsufficientBalanceException;
import com.code.exception.UserNotLogedinException;
import com.code.model.BillPayment;
import com.code.model.CurrentSessionUser;
import com.code.model.Customer;
import com.code.model.Transaction;
import com.code.model.Wallet;
import com.code.repository.BankAccountDao;
import com.code.repository.BillPaymentDao;
import com.code.repository.CustomerDAO;
import com.code.repository.SessionDAO;
import com.code.repository.TransactionDao;
import com.code.repository.WalletDao;

@Service
public class BillPaymentServiceImpl implements BillPaymentService {

    @Autowired
    private BillPaymentDao billDao;

    @Autowired
    private SessionDAO sessionDao;

    @Autowired
    private CustomerDAO cDao;

    @Autowired
    private WalletDao walletDao;

    @Autowired
    private TransactionDao transactionDao;

    @Override
    @Transactional  // Ensures ACID properties (atomic operations)
    public BillPayment makeBillPayment(BillPayment billpayment, String uniqueId)
            throws InsufficientBalanceException, UserNotLogedinException {

        // 1. Validate session (User must be logged in)
        CurrentSessionUser currentUser = sessionDao.findByUuid(uniqueId)
                .orElseThrow(() -> new UserNotLogedinException("Please Login first"));

        // 2. Fetch customer and wallet
        Customer customer = cDao.findById(currentUser.getUserId())
                .orElseThrow(() -> new UserNotLogedinException("Customer not found"));
        Wallet wallet = customer.getWallet();

        // 3. Check sufficient balance
        if (wallet.getBalance() < billpayment.getAmount()) {
            throw new InsufficientBalanceException("Insufficient balance in wallet, Add money to your wallet");
        }

        // 4. Deduct amount from wallet and save
        wallet.setBalance(wallet.getBalance() - billpayment.getAmount());
        walletDao.save(wallet);

        // 5. Save bill payment details
        billpayment.setWalletId(wallet.getWalletId());
        billpayment.setTime(LocalDateTime.now());
        BillPayment completedPayment = billDao.save(billpayment);

        // 6. Create and save transaction record
        Transaction transaction = new Transaction();
        transaction.setDescription(billpayment.getBilltype() + " successful");
        transaction.setAmount(billpayment.getAmount());
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setTransactionType(billpayment.getTransactionType());
        transaction.setWalletId(wallet.getWalletId());

        transactionDao.save(transaction);

        return completedPayment;
    }

    @Override
    public Set<BillPayment> viewBillPayments(String uniqueId) throws UserNotLogedinException {

        // Validate session
        CurrentSessionUser currentUser = sessionDao.findByUuid(uniqueId)
                .orElseThrow(() -> new UserNotLogedinException("Please Login first"));

        // Fetch customer & wallet
        Customer customer = cDao.findById(currentUser.getUserId())
                .orElseThrow(() -> new UserNotLogedinException("Customer not found"));

        // Return all bill payments for this wallet
        return billDao.findByWalletId(customer.getWallet().getWalletId());
    }
}
