package com.gl.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

public class DB_Connect {
 public static void main(String arhs[]) {
	 try {
		 String url = "jdbc:mysql://localhost:3306/wipro_hiber";
		 String username = "root";
		 String password = "Gosgow@200215";
		 
		 SimpleDriverDataSource dataSource = new SimpleDriverDataSource();
		 dataSource.setDriver(new com.mysql.cj.jdbc.Driver());
		 dataSource.setUrl(url);
		 dataSource.setUsername(username);
		 dataSource.setPassword(password);
		 
		 JdbcTemplate template = new JdbcTemplate(dataSource);
		 String insertSql = "insert into hotel (name, address) values(?,?)";
		 template.update(insertSql,"Mercury","Mumbai");
	 }catch(Exception e) {
		 System.out.println("Error in Spring JDBC :"+e.getMessage());
	 }
 }
}
