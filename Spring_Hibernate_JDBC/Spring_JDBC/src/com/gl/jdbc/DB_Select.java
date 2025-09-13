package com.gl.jdbc;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

public class DB_Select {
		public static void main(String args[]) {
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
				String select = "select * from hotel";
				List<Hotel> hotel = template.query(select, new RowMapper() {
					 
					 public Object mapRow(ResultSet rs, int rowNum) {
						 try {
							 Hotel temp = new Hotel();
							 temp.setId(rs.getInt("id"));
							 temp.setName(rs.getString("name"));
							 temp.setAddress(rs.getString("address"));
							
							 return temp;
						 }
						 catch(Exception e ) {
							 System.out.println("error in RowMapper:"+e.getMessage());
							 return null;
						 }
					 }
					 });
				System.out.println("---------------------");
				for(int i=0;i<hotel.size();i++) {
					Hotel temp = (Hotel) hotel.get(i);
					System.out.println("Name:"+temp.getName()+"   Address:"+temp.getAddress());
				}
				}catch(Exception e) {
				System.out.println("Error in db spring:"+ e.getMessage());	
				}
			
		}
	}
		
		
		
		 

		

