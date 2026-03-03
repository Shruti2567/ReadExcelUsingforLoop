package com.wd.uploadExcel.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.wd.uploadExcel.service.AccountService;

@Controller
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    // Constructor Injection (Recommended)
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Load Upload Page
    @GetMapping
    public String loadHomePage() {
        return "account-upload";
    }

    // Handle File Upload
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) {

        try {

            if (file.isEmpty()) {
                model.addAttribute("message", "Please select a file!");
                model.addAttribute("type", "error");
                return "account-upload";
            }

//            accountService.saveAccountsToDb(file);
            accountService.readExcel(file) ;
//            model.addAttribute("message", "Data successfully added to database! ");
//            model.addAttribute("type", "success");

        } catch (Exception e) {

            model.addAttribute("message", "Error while saving data to database ");
            model.addAttribute("type", "error");
        }

        return "account-upload";
    }
}