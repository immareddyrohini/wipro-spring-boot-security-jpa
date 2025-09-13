package com.gl.wipro;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gl.wipro.simCardService;

@Controller
public class simCardController {

	@RequestMapping("/")
	public String addSimCardform() {
		return "addSimCard";
	}
	
	@PostMapping("/savesim")
	public String readSimCard(@RequestParam("company") String company, @RequestParam("planName") String planName) {
		simCardService service = new simCardService();
		boolean status = service.addSimCard(company, planName);
		if(status==true) {
			return "simcardsuccess";
		}
		else {
			return "simcardfailure";
		}
	}
	 @RequestMapping("/sim-list")
		public String readHotels(Model model) {
			 simCardService service = new simCardService();
			 List<simCard> simcard = service.getAllSimCards();
			 if(simcard == null) {
				 return "simlisterror";
			 }
			 else {
				 model.addAttribute("simcard",simcard);
				 return "simlist";
			 }
	 
		}		
}
