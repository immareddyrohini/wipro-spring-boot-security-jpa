package com.gl.wipro;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;

import com.gl.wipro.simCard;

public class simCardService {
 public boolean addSimCard(String company, String planName) {
	 try {
		 String url="jdbc:mysql://localhost:3306/wipro_hiber";
		 String username= "root";
		 String password = "Gosgow@200215";
		 
		 SimpleDriverDataSource dataSource = new SimpleDriverDataSource();
		 dataSource.setDriver(new com.mysql.cj.jdbc.Driver());
		 
		 dataSource.setUrl(url);
		 dataSource.setUsername(username);
		 dataSource.setPassword(password);
		 
		 JdbcTemplate template = new JdbcTemplate(dataSource);
		 String insertSql = "insert into simcard(company, planName) values(?,?)";
		 template.update(insertSql,company,planName);
		 
		 return true;
	 }catch(Exception ex) {
		 System.out.println("Error in add simCard :"+ex.getMessage());
		 return false;
	 }
 }
 //SIM LIST
 public List getAllSimCards() {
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
			 String select = "select * from simcard";
			
			 List<simCard> simcard = template.query(select, new RowMapper() {
					 
					 public Object mapRow(ResultSet rs, int rowNum) {
						 try {
							 simCard temp = new simCard();
							 temp.setId(rs.getInt("id"));
							 temp.setCompany(rs.getString("company"));
							 temp.setPlanName(rs.getString("planName"));
							
							 return temp;
						 }
						 catch(Exception ex ) {
							 System.out.println("error in RowMapper:"+ex.getMessage());
							 return null;
						 }
					 }
					 });
			 
			 return simcard;
			 
	}
		
		catch(Exception ex) {
		 System.out.println("error in RowMapper:"+ex.getMessage());
			 return null;
	}
		
		
		
		
		}

	 
 
}
