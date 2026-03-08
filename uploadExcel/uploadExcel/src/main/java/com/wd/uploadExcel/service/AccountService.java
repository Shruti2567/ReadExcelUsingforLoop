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
    
    
    
    public static void validateExcelFile(MultipartFile file) {

    if (file == null || file.isEmpty()) {
        throw new IllegalArgumentException("File is empty. Please upload a valid Excel file.");
    }

    // 1. Validate File Extension
    String fileName = file.getOriginalFilename();

    if (fileName == null || !fileName.toLowerCase().endsWith(".xlsx")) {
        throw new IllegalArgumentException("Invalid file type. Only .xlsx files are allowed.");
    }

    // 2. Validate File Name Length (Windows limit)
    if (fileName.length() > 255) {
        throw new IllegalArgumentException("File name exceeds Windows limit (255 characters).");
    }

    // 3. Validate File Size (0KB < size < 200KB)
    long fileSize = file.getSize(); // bytes

    if (fileSize <= 0) {
        throw new IllegalArgumentException("File size must be greater than 0 KB.");
    }

    if (fileSize > 200 * 1024) {  // 200 KB
        throw new IllegalArgumentException("File size must be less than 200 KB.");
    }
}
    
    
    
    
    
    

}
