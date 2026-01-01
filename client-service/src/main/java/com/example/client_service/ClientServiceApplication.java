package com.example.client_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient  // Active l'enregistrement auprès d'Eureka
public class ClientServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(ClientServiceApplication.class, args);
	}

	@org.springframework.context.annotation.Bean
	org.springframework.boot.CommandLineRunner commandLineRunner(com.example.client_service.repositories.ClientRepository clientRepository) {
		return args -> {
			clientRepository.save(new com.example.client_service.entities.Client(null, "Amine SAFI", 23f));
			clientRepository.save(new com.example.client_service.entities.Client(null, "Amal ALAOUI", 22f));
			clientRepository.save(new com.example.client_service.entities.Client(null, "Samir RAMI", 22f));
			
			clientRepository.findAll().forEach(c -> {
				System.out.println(c.toString());
			});
		};
	}
}
