package com.aravind.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aravind.model.PhoneBook;
import com.aravind.service.PhoneServiceImpl;

@Controller
public class PhoneController {
	
	@Autowired
	private PhoneServiceImpl impl;
	
	@GetMapping("/saveform")
	public String loadForm(Model model) {
		model.addAttribute("phone",new PhoneBook());
		return "index";
	}
	
	@PostMapping("/saveform")
	public String submitForm(@Validated @ModelAttribute("phone") PhoneBook phoneBook,BindingResult result,Model model) {
		if(result.hasErrors()) {
			return "index";
		}
		impl.saveContact(phoneBook);
		model.addAttribute("msg","data saved success..!"+phoneBook.getId());
		return  "index"; //"redirect:getform";
	}
	
	@GetMapping("/getform")
	public String loadGetForm(Model model) {
		model.addAttribute("data",new PhoneBook());
		return "dashboard";
	}
	
	@GetMapping("/getformdata")
	public String GetForm(@RequestParam Integer id, Model model) {
		PhoneBook data = impl.getContact(id);
		if(data!=null) {
			if(id!=null) {
				model.addAttribute("data", data);
			}
			else {
				model.addAttribute("message", "contact not found..!");
			}
			return "dashboard";
		}
		else {
			return "error";
		}
	}
	
	@GetMapping("/edit")
	public String editContact(@RequestParam Integer id,Model model) {
		PhoneBook data = impl.getContact(id);
		if(data!=null) {
			model.addAttribute("phone", data);
			return "index";
		}
		return "dashboard";
	}
	
	@GetMapping("/delete")
	public String deleteContact(@RequestParam Integer id, Model model) {
	    boolean flag = impl.deleteContact(id);
	    if (flag) {
	        model.addAttribute("message", "Contact deleted successfully.");
	    } else {
	        model.addAttribute("message", "Contact not found or could not be deleted.");
	    }
	    return "dashboard";  
	}

}
