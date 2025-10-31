package com.damm.app.crap.app.To_Do_App;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.validation.Valid;

@Controller
@SessionAttributes("name")
public class To_Do_Controller {
	public To_Do_Controller(To_Do_Service td) {
		super();
		this.td = td;
	}

	private To_Do_Service td;

	@RequestMapping("list")
	public String showlists(ModelMap mp) {
		String username = getloggedinusername(mp);
		List<To_Do> lp = td.findbyusername(username);
		mp.put("to_do_list", lp);
		return "forward:/WEB-INF/jsp/list.jsp";
	}

	@RequestMapping(value = "addtodo", method = RequestMethod.GET)
	public String shownewtodo(ModelMap mp) {
		String username = getloggedinusername(mp);
		To_Do todo = new To_Do(0, username, "", LocalDate.now().plusYears(2), false);
		mp.put("todo", todo);
		return "forward:/WEB-INF/jsp/todo.jsp";
	}

	private String getloggedinusername(ModelMap mp) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		return authentication.getName();
	}

	@RequestMapping(value = "addtodo", method = RequestMethod.POST)
	public String addnewtodo(ModelMap mp, @Valid To_Do todo, BindingResult result) {

		if (result.hasErrors())
			return "forward:/WEB-INF/jsp/error.jsp";
		String username = getloggedinusername(mp);
		td.addtodo(username, todo.getDescription(), todo.getTargetdate(), false);
		return "redirect:/list";
	}

	@RequestMapping("deletetodo")
	public String deletetodo(@RequestParam int id) {
		td.deletebyid(id);
		return "redirect:/list";
	}

	@RequestMapping(value = "updatetodo", method = RequestMethod.GET)
	public String updatetodo(@RequestParam int id, ModelMap mp) {
		To_Do todo = td.findbyid(id);
		mp.addAttribute("todo", todo);
		return "forward:/WEB-INF/jsp/todo.jsp";
	}

	@RequestMapping(value = "updatetodo", method = RequestMethod.POST)
	public String updatenewtodo(ModelMap mp, @Valid To_Do todo, BindingResult result) {

		if (result.hasErrors())
			return "forward:/WEB-INF/jsp/error.jsp";
		String username = getloggedinusername(mp);
		todo.setUsername(username);
		td.updatetodo(todo);
		return "redirect:/list";
	}
}
