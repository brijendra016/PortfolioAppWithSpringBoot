package com.portfolio_app.com_portfolio_app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	    @GetMapping("/")
	    public String index() {
	        return "index"; // maps to templates/index.html
	    }

	    @GetMapping("/about")
	    public String about() {
	        return "about";
	    }

	    @GetMapping("/education")
	    public String projects() {
	        return "education";
	    }

	    @GetMapping("/contact")
	    public String contact() {
	        return "contact";
	    }
	    
	    @GetMapping("/skill")
	    public String skill() {
	        return "skill";
	    }
	

}
