package com.aravind.model;


import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement
public class Book1 {
	private Integer id;
	private String name;
	private String author;
}
