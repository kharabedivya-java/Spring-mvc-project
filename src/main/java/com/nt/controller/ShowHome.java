package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller //-->web application used in spring mvc
public class ShowHome {

	@RequestMapping("/home")
	public String showHome() {
		return "welcome";//-->jsp page
	}
}
