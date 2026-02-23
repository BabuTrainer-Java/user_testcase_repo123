package com.example.demo.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.example.demo.model.User;
import com.example.demo.repo.UserImple;

class UserServiceTest {

	@Test
	void testUserService() {
		//  mock  Obj
		UserImple repo = Mockito.mock(UserImple.class);
		when(repo.findByName(101)).thenReturn(new User(101, "Ravi","hyd"));
		UserService service = new UserService(repo);
		User u=service.getService(101);
		assertEquals("Ravi", u.getName());	
	}

	@Test
	void testGetService() {
		fail("Not yet implemented");
	}

}
