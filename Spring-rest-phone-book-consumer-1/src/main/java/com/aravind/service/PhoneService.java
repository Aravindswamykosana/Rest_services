package com.aravind.service;

import com.aravind.model.PhoneBook;

public interface PhoneService {
	public PhoneBook saveContact(PhoneBook book);
	public PhoneBook getContact(Integer id);
	public boolean deleteContact(Integer id);
}
