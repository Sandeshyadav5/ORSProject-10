package com.rays.autowired.byname;

import org.springframework.stereotype.Component;

@Component("pp")
public class UserDaoImpl implements UserDaoInt{

	@Override
	public void add() {
		System.out.println(" add method.....");
		
		
	}
	
	
	

}
