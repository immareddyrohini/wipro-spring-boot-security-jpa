package com.gl.libs;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

public class DBConnect1 {
public static void main(String args[]) {
	try {
		String url = "jdbc:mysql://localhost:3306/wipro_2025_java_web";
		String username = "root";
		String password = "Gosgow@200215";
		
		SimpleDriverDataSource dataSource = new SimpleDriverDataSource();
		dataSource.setDriver(new com.mysql.cj.jdbc.Driver());
		dataSource.setUrl(url);
		dataSource.setUsername(username);
		dataSource.setPassword(password);
		
		JdbcTemplate template = new JdbcTemplate(dataSource);
		String insert = "insert into book(name,author,price) value(?,?,?)";
		//template.update(insert,"book1","author1",200);
		//template.update(insert,"book2","author2",300);
		//template.update(insert,"book3","author3",400);
		//template.update(insert,"book5","author5",600);
		String update1 = "update book set id=5 where id=6";
		template.execute(update1);
		
		
	}catch(Exception e) {
		System.out.println("Error in DBConnect1:"+e.getMessage());
		
	}
}
}
