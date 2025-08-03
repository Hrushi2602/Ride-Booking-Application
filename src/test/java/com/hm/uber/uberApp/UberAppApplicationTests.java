package com.hm.uber.uberApp;

import com.hm.uber.uberApp.entities.User;
import com.hm.uber.uberApp.security.JWTService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UberAppApplicationTests {

	@Autowired
	private JWTService jwtService;

//	@Test
//	void contextLoads() {
//
//		User user = new User();
//		user.setId(4L);
//		user.setEmail("hurshimahalle@gmail.com");
//		user.setPassword("342739");
//
//		String token = jwtService.generateToken(user);
//
//		System.out.println(token);
//
//		Long id = jwtService.getUserIdFromToken(token);
//
//		System.out.println(id);
//
//	}

}
