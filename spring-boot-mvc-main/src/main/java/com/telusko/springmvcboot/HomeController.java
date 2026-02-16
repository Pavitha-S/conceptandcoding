package com.telusko.springmvcboot;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.ModelFactory;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.telusko.springmvcboot.model.Alien;
import com.telusko.springmvcboot.repo.AlienRepo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	
	@Autowired
	AlienRepo repo;
	
	@RequestMapping("/home")
	public String home()
	{
		return "index";
	}
	
	@RequestMapping("/add")
	public ModelAndView add(@RequestParam("num1") int num1,@RequestParam("num2") int num2)
	{
		ModelAndView mv=new ModelAndView();
		mv.setViewName("result");
		
		
		int num3=num1+num2;
		
		mv.addObject("num3",num3);
		//session.setAttribute("num3", num3);
		
		return mv;
	}
	
	@RequestMapping("/homeModel")
	public String homeModel()
	{
		return "indexModel";
	}
	
	
	// adding alien object with the request param that is assigning the objects
	@PostMapping("/addAlien")
	public String addAlien(@RequestParam("aid") int aid, @RequestParam("aname") String aname,Model m)
	{
		
		Alien alien=new Alien();
		alien.setAid(aid);
		alien.setAname(aname);
		
		m.addAttribute("a1",alien);
		repo.save(alien);
		
		
		return "resultModel";
	}
	
	//fetching all the data from the data base
	@GetMapping("/getAliens")
	public String getAliens(Model m)
	{
		
		m.addAttribute("result",repo.findAll());
		return "showAliens";	
	}
	
	// Fetching data based on the id
	
	@GetMapping("/getAlien")
	public String getAlien(@RequestParam int aid,Model m)
	{
		m.addAttribute("result",repo.getOne(aid));
		return "showAliens";
		
	}
	
	// adding alien object with the help of Model Attribute without the hel of request Parameters
	
	@PostMapping("/addAlienModel")
	public String addAlienModel(@ModelAttribute Alien a)
	{
		repo.save(a);
		return "resultModel";
		
	}
	
	//Model Attribute at the method level
	
	@ModelAttribute
	public void modelData(Model m)
	{
		m.addAttribute("name","Aliens");
	}
	
	//Getting aliens result in the post map
	
	@GetMapping(path="/getAliensJson",produces= {"application/json"})
	@ResponseBody
	public List<Alien> getAliens()
	{
		List<Alien> aliens=repo.findAll();
		return aliens;
	}
	
	
	@PostMapping(path="/addAlienJson",consumes= {"application/json"})
	@ResponseBody
	public Alien addAlienJson(@RequestBody Alien a)
	{
		System.out.println(a.toString());
		repo.save(a);
		
		return a;
		
	}
	
	
	
	

}
