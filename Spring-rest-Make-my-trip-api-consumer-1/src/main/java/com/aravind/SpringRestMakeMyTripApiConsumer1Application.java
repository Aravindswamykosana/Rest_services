package com.aravind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.reactive.function.client.WebClient;


import reactor.core.Disposable;

@SpringBootApplication
public class SpringRestMakeMyTripApiConsumer1Application {

	static String GET_URL = "http://localhost:8080/get/{id}";
	public static void main(String[] args) {
		SpringApplication.run(SpringRestMakeMyTripApiConsumer1Application.class, args);
		
		WebClient web = WebClient.create();
		System.out.println("hi start");
		web.get()
		.uri(GET_URL,2)
		.retrieve()
		.bodyToMono(String.class)
		.subscribe(SpringRestMakeMyTripApiConsumer1Application::handler);//async call
		System.out.println("hi end");
	}
	
	public static void handler(String response) {
		System.out.println("data retrieved..!"+response);
	}
	
	//synchronous call
//	hi start
//	{"ticketCost":498.59,"ticketStatus":"confirmed..!","ticketNum":2,"name":"skejfnk","age":54,"from":"mndfjn","to":"sndfkn","trainNum":5454}
//	hi end

//	System.out.println("hi start");
//	System.out.println(web.get()
//	.uri(GET_URL,2)
//	.retrieve()
//	.bodyToMono(String.class)
//	.block());
//	System.out.println("hi end");

//	Asynchronous call no need  to thread wait for the response.
//	hi start
//	hi end
//	data retrieved..!{"ticketCost":498.59,"ticketStatus":"confirmed..!","ticketNum":2,"name":"skejfnk","age":54,"from":"mndfjn","to":"sndfkn","trainNum":5454}

//	WebClient web = WebClient.create();
//	System.out.println("hi start");
//	web.get()
//	.uri(GET_URL,2)
//	.retrieve()
//	.bodyToMono(String.class)
//	.subscribe(SpringRestMakeMyTripApiConsumer1Application::handler);//async call
//	System.out.println("hi end");
}
