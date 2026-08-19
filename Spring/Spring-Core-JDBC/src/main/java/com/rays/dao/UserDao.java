package com.rays.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.rays.dto.UserDto;


@Repository
public class UserDao {
	
	private JdbcTemplate jdbcTemplate;

	@Autowired
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	public int add(UserDto dto) {
		
		String sql="insert into st_user values(?,?,?,?,?)" ;
		
		jdbcTemplate.update(sql, dto.getId(),dto.getFirstName(),dto.getLastName(),dto.getLogin(),dto.getPassword());
		
		return dto.getId();
	}
    public void update(UserDto dto) {
		
		String sql="update st_user set first_name=?, last_name=?, login=?, password=? where id=?" ;
		
		int i =jdbcTemplate.update(sql,dto.getFirstName(),dto.getLastName(),dto.getLogin(),dto.getPassword(), dto.getId());
		
		System.out.println("data successfully updated:: "+ i);
 
    }
    public void delete(int id) {
		
		String sql="delete from st_user where id=?" ;
		
		 int i=jdbcTemplate.update(sql, id);
		 System.out.println("data successfully deleted:: "+ i);
		
		
	}

}
