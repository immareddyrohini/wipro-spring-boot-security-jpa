package com.gl.libs;

import java.sql.ResultSet;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;



public class DBSelect1 {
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
			String select = "select * from book";
			
			List products = template.query(select, new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) {
					try {
						book temp = new book();
						temp.setId(rs.getInt("id"));
						temp.setName(rs.getString("name"));
						temp.setAuthor(rs.getString("author"));
						temp.setPrice(rs.getDouble("price"));
						return temp;
					}catch(Exception e ) {
						System.out.println("Error in RowMapper:"+e.getMessage());
						return null;
					}
				}
			});
			System.out.println("---------------------");
			for(int i=0;i<products.size();i++) {
				book temp = (book) products.get(i);
				System.out.println("Id:"+temp.getId()+",Name:"+temp.getName()+",author:"+temp.getAuthor()+",price:"+temp.getPrice());
			}
			
		}catch(Exception e) {
			System.out.println("Error in DBConnect1:"+e.getMessage());
			
		}
	}
}
