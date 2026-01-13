/*
	Finds the BankAccount Details using the walletId field.
 */
package com.code.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;	//Provides pre-built database operations without writing any code
import org.springframework.stereotype.Repository;

import com.code.model.BankAccount;

@Repository
public interface BankAccountDao extends JpaRepository<BankAccount, Integer>{
	// JpaRepository<TypeOfEntity, typeOfPrimaryKey>

	// Spring Boot can generate methods automatically based on naming conventions
	// findBy + FieldName (the field name must match exact as the attribute name in the entity, with first alphabet capital)
	public BankAccount findByWalletId(Integer walletId);	
    
}
