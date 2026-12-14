package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class SendMailApplication {

@Autowired	
private SendMailService sendMailService; 
	public static void main(String[] args) {
		SpringApplication.run(SendMailApplication.class, args);
	}
	@EventListener(ApplicationReadyEvent.class)
	public void sendMail() {
		sendMailService.sendEmail (
				"divyashreesenthilkumar@gmail.com","Hi from subject","Hey just checking !");
	}

}
