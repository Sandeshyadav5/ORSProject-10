package com.rays.service;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.rays.dao.UserDao;
import com.rays.dto.UserDto;
@Service
public class UserService {
	@Autowired
	UserDao dao;
	
	@Transactional(propagation =Propagation.REQUIRED)
	public int add(UserDto dto) {
		
		return dao.add(dto);
		
	}

}
