package com.rays.autowired.bytype;

import org.springframework.stereotype.Component;

@Component
public class UserDaoImplt implements UserDaoIntt{

	@Override
	public void add() {
		System.out.println(" add method.....");
		
		
	}
	
	
	

}
