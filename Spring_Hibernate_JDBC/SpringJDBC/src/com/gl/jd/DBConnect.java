package com.gl.jd;
 import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;
public class DBConnect {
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
			String insert = "insert into product (name,price, discount, unit) values(?,?,?,?)";
			//template.execute(insert);
			template.update(insert, "watermelon",100,10,3);
			//template.update(insert, "watermelon",100,10,3);
			//template.execute(insert);
		}
		catch(Exception e) {
			System.out.println("Error in db spring:"+ e.getMessage());		}
	}
}
