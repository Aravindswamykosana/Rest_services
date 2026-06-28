package com.aravind.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aravind.model.PhoneBook;
import com.aravind.repo.PhoneBookRepo;
@Service
public class PhoneServiceImpl implements PhoneService {

	@Autowired
	private PhoneBookRepo repo;
	@Override
	public PhoneBook saveContact(PhoneBook book) {
		PhoneBook phone = repo.save(book);
		return phone;
	}

	@Override
	public PhoneBook getContact(Integer id) {
		Optional<PhoneBook> data=repo.findById(id);
		if(data.isPresent()) {
			return data.get();
		}
		return null;
	}

	@Override
	public PhoneBook deleteContact(Integer id) {
		Optional<PhoneBook> data = repo.findById(id);
		if(data.isPresent()) {
			repo.deleteById(id);
			return data.get();
		}
		return null;
	}

	public List<PhoneBook> getAll() {
		return repo.findAll();
	}
	
}
