package klu.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.modal.MenusManger;

@RestController
@RequestMapping("/menus")
@CrossOrigin(origins = "*")
public class MenusController {
	
	@Autowired
	MenusManger MM;
	
	@PostMapping("/getmenus")
	public String getMenus()
	{
		return MM.getMenus();
	}
	
	@PostMapping("/getmenusbyrole")
	public String getMenusByRole(@RequestBody Map<String, String> data)
	{
		return MM.getMenusByRole(data.get("csrid"));
	}
}


// /list.png Job Postings
// /logo.png Job Search
// /profile.png My Profile

//select * from s41_jobportalmenus;

// http://localhost:1006/menus/getmenus
