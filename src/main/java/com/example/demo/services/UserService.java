package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repo.UserImple;

@Service
public class UserService {
@Autowired
UserImple  repo;

public UserService(UserImple repo) {
	super();
	this.repo = repo;
}
public User  getService(int id)
{
return  repo.findByName(id);	
}
}