package com.aravind.model;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement
public class Demo {
	private int id;
	private String name;
	private String msg;
}
