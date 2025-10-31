package com.damm.app.crap.app.login;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("name")
public class WelcomeController {

	// pass data from view to controller use model
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String WelcomePage(ModelMap m) {
		m.put("name", getloggedusername());
		return "forward:/WEB-INF/jsp/welcome.jsp";
	}

	private String getloggedusername() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		return authentication.getName();
	}

}
