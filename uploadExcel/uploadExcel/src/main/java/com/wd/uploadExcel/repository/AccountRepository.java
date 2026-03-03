package com.wd.uploadExcel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wd.uploadExcel.dto.Account;

public interface AccountRepository extends JpaRepository<Account, Integer>{

}
