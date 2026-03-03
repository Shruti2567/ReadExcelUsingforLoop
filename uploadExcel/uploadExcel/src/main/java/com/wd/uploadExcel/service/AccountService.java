package com.wd.uploadExcel.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.wd.uploadExcel.dto.Account;
import com.wd.uploadExcel.repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    /**
     * Save accounts from uploaded Excel file into database
     */
    public void saveAccountsToDb(MultipartFile file) {

        if (!ExcelUploadService.hasExcelFormat(file)) {
            throw new IllegalArgumentException("Invalid file format. Please upload an Excel file.");
        }

        try {
            List<Account> accounts =
                    ExcelUploadService.getAccountDataFromExcel(file.getInputStream());

            if (accounts.isEmpty()) {
                throw new RuntimeException("Excel file contains no data.");
            }

            accountRepository.saveAll(accounts);

        } catch (IOException e) {
            throw new RuntimeException("Failed to process Excel file: " + e.getMessage());
        }
    }

    /**
     * Fetch all accounts from database
     */
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
    
    public void readExcel(MultipartFile file) {
        if (!ExcelUploadService.hasExcelFormat(file)) {
            throw new IllegalArgumentException("Invalid file format.");
        }

        try {
            ExcelUploadService.readExcel(file.getInputStream());
        } catch (Exception e) {
            e.printStackTrace();   // NEVER leave catch empty
        }
    }
    
    
    
    
    
    
    
    
    
    
}