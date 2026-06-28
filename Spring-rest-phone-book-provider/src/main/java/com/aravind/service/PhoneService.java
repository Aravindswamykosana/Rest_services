package com.aravind.service;

import java.util.List;

import com.aravind.model.PhoneBook;

public interface PhoneService {
	public PhoneBook saveContact(PhoneBook book);
	public PhoneBook getContact(Integer id);
	public PhoneBook deleteContact(Integer id);
	public List<PhoneBook> getAll();
}
