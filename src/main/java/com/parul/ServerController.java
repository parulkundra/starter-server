package com.parul;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.parul.entity.User;
import com.parul.service.AuthService;
import com.parul.service.DbService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ServerController {
	
	private final DbService dbService;
	private final AuthService authService;
	
	private final String userEmail = "rahil.talwar@gmail.com";
	
	@GetMapping("/")
	public String index (Model model, @RequestHeader(value="User-agent") String ip, OAuth2AuthenticationToken token) throws IOException {
		if (token == null) {
			return "index";
		}
		return getUser(model, ip, token);
	}
	
	@GetMapping("/login")
	public String login (Model model) throws IOException {
		return "login";
	}
	
	@GetMapping("/logout")
	public String logout (Model model) throws IOException {
		return index(model, null, null);
	}
	
	@GetMapping("/user")
	public String getUser (Model model, @RequestHeader(value="User-agent") String ip, OAuth2AuthenticationToken token) throws IOException {
		
		User user = getUser(token);
		if (user == null) {
			return "index";
		}
		
		model.addAttribute("user", user);
		model.addAttribute("df", DateTimeFormatter.ofPattern("dd-MM-yyyy"));
		
		return "user";
	}
	
	@GetMapping("/history")
	public String getHistory (Model model, OAuth2AuthenticationToken token) throws IOException {
		
		User user = getUser(token);
		if (user == null) {
			return "index";
		}
		
		model.addAttribute("user", user);
//		model.addAttribute("histories", dbService.getHistoryByUserEmail(user.getEmail()));
		model.addAttribute("df", DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
		
		return "history";
	}
	
	//local testing
	private User getUser(OAuth2AuthenticationToken token) {
//		List<User> users = dbService.getUserByEmail(userEmail);
//		if (CollectionUtils.isEmpty(users)) {
//			return null;
//		}
//		return users.get(0);
		try {
			return authService.getUserDetails(token);
		} catch (Exception e) {
			return null;
		}
	}
	
	
	@GetMapping("/addUsers")
	public String addTestUsers() throws IOException {
		
		User user = new User();
		user.setName("Parul Kundra");
		user.setEmail("parul.kundra@gmail.com");
		user.setAuthProvider("Google");
		user.setCreationDate(LocalDate.now());
		dbService.saveUser(user);
		
		User user1 = new User();
		user1.setName("Rahil Talwar");
		user1.setEmail("rahil.talwar@gmail.com");
		user1.setAuthProvider("Google");
		user1.setCreationDate(LocalDate.now());
		dbService.saveUser(user1);
		
		User user2 = new User();
		user2.setName("Arjun Raj Talwar");
		user2.setEmail("arjunraj.talwar@gmail.com");
		user2.setAuthProvider("Google");
		user2.setCreationDate(LocalDate.now());
		dbService.saveUser(user2);

		return "user";
	}

}
