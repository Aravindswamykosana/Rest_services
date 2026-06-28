package com.aravind.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aravind.model.PhoneBook;

public interface PhoneBookRepo extends JpaRepository<PhoneBook, Integer>{

}
