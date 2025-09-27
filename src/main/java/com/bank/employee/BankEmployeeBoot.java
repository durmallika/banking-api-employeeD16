package com.bank.employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.http.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Set;

@EnableDiscoveryClient
@SpringBootApplication
public class BankEmployeeBoot implements CommandLineRunner{
	

	public static void main(String[] args) {
		SpringApplication app=new SpringApplication(BankEmployeeBoot.class);
		app.run(args);
		Set<String> strings=app.getSources();
		System.out.println("_________[[ARGS]]_____________" +strings);
	}
	
	 @Autowired
	  private RestTemplateBuilder restTemplate;

	@Override
	public void run(String... args) throws Exception {
		       try {
		           HttpHeaders headers = new HttpHeaders();
		           headers.setAccept(Arrays.asList(MediaType.APPLICATION_OCTET_STREAM));
		           HttpEntity<String> entity = new HttpEntity<>(headers);
		           ResponseEntity<byte[]> response = restTemplate.build()
		                                                         .exchange("https://imgd.aeplcdn.com/476x268/bw/models/hero-hf-deluxe-kick-spoke-bsvi20200602163327.jpg", HttpMethod.GET, entity, byte[].class);
		           Files.write(Paths.get("d:\\demo1.jpf"), response.getBody());
		           System.out.println("Ahahah!!! downloading is done!!");
		       }catch (Exception e){
		           e.printStackTrace();
		       }
		   }
}
