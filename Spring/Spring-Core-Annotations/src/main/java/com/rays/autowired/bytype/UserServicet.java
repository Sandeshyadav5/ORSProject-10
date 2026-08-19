package com.rays.autowired.bytype;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class UserServicet {
	
	@Autowired
	private UserDaoIntt userDao;
	
	public void add(){
		userDao.add();
	}

}
