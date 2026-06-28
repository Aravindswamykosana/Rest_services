package com.aravind.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PhoneBook {
	private Integer id;
	@NotBlank(message = "name mandatory..!")
	private String name;
	@NotBlank
	@Email(message = "mail mandatory..!")
	private String email;
	@NotNull(message = "num mandatory..!")
	private Long phoneNum;
}
