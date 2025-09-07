package org.jsp.adminmvc.controller;

import org.jsp.adminmvc.dao.AdminDao;
import org.jsp.adminmvc.dto.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AdminController {
	@Autowired
	private AdminDao adminDao;
	
	@RequestMapping("/open-register")
	public ModelAndView openRegister(ModelAndView view) {
		view.setViewName("register");
		view.addObject("m",new Admin());
		return  view;
	}
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	public ModelAndView register(@ModelAttribute Admin a, ModelAndView view) {
		a = adminDao.saveAdmin(a);
		view.setViewName("print");
		view.addObject("message","Merchant saved with Id:"+ a.getId());
		return view;
	}

	
	@RequestMapping("/open-view")
	public String openView(String view) {
		return view;
	}
	
	@GetMapping(value="/find-by-id")
	public ModelAndView findById(@RequestParam int id, ModelAndView view) {
		Admin a = adminDao.findAdminById(id);
		if(a != null) {
			view.setViewName("display");
			view.addObject("a", a);
			return view;
		}
		view.setViewName("print");
		view.addObject("message","Invalid Merchant u");
		return view;
	}
	
	@GetMapping(value="/verify-by-phone")
	public ModelAndView verifyByPhone(@RequestParam long phone, @RequestParam String password, ModelAndView view) {
		Admin a = adminDao.verifyAdmin(phone, password);
		if(a!=null) {
			view.setViewName("display");
			view.addObject("a", a);
			return view;
		}
		view.setViewName("print");
		view.addObject("message","Invalid Phone Number or Password");
		return view;
	}
	
	@GetMapping(value = "/verify-by-email")
	public ModelAndView verifyByEmail(@RequestParam String email,@RequestParam String password,ModelAndView view) {
		Admin a = adminDao.verifyAdmin(email, password);
		if(a != null) {
			view.setViewName("display");
			view.addObject("a", a);
			return view;
		}
		view.setViewName("print");
		view.addObject("message","Invalid Email Id or Password");
		return view;
	}
	
	
	
	
}
