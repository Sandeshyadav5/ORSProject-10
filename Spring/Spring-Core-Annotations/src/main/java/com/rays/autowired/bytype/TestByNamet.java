package com.rays.autowired.bytype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.rays.AppConfig;

public class TestByNamet {
	 public static void main(String[] args) {
	ApplicationContext	context= new AnnotationConfigApplicationContext(AppConfig.class);
	
	UserServicet ss = context.getBean("userServicet", UserServicet.class);

	ss.add();

	}

}
