	package com.example.demo.util;
	
	import java.util.List;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.boot.CommandLineRunner;
	import org.springframework.stereotype.Component;
	
	import com.example.demo.dto.Address;
	import com.example.demo.dto.User;
	import com.example.demo.service.UserService;
	
	@Component
	public class DataInitializer implements CommandLineRunner{
		
		@Autowired UserService userService;
	
		@Override
		public void run(String... args) throws Exception {
			
				User user1 = new User("Payal");
				user1.setEmail("payal@abc.com");
				Address address1 = new Address("123 Main St", "CityA", "StateA", "12345");
				Address address2 = new Address("456 Elm St", "CityB", "StateB", "67890");
				user1.setAddresses(List.of(address1, address2));
				userService.createUser(user1);
				
				User user2 = new User("Ritu");
				user2.setEmail("Ritu@abc.com");
				Address address3 = new Address("125 Main St", "CityA", "StateA", "12345");
				Address address4 = new Address("458 Elm St", "CityB", "StateB", "67890");
				user2.setAddresses(List.of(address3, address4));
				userService.createUser(user2);
		}
	
	}
