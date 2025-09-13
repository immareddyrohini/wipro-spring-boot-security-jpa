package com.gl.jdbc;

import java.sql.ResultSet;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.SimpleDriverDataSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HotelController {
	 @RequestMapping("/")
	  public String addHotelForm() {
		  return "addHotel";
	  }
	 @PostMapping("/savehotel")
	 public String saveHotel(@RequestParam("name") String name, @RequestParam("address") String address) {
		 HotelService service = new HotelService();
		 boolean status = service.addHotel(name,address);
		 if(status==true) {
			 return "insertsuccess";
		 }
		 else {
			 return "inserfail";
		 }
	 }
		 @RequestMapping("/hotel-list")
		public String readHotels(Model model) {
			 HotelService service = new HotelService();
			 List hotel = service.getAllHotels();
			 if(hotel == null) {
				 return "hotellisterror";
			 }
			 else {
				 model.addAttribute("hotel",hotel);
				 return "hotellist";
			 }
	 
		}				 
	 
		 }
