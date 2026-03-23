package com.insurance.action;

import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.springframework.beans.factory.annotation.Autowired;

import com.insurance.model.User;
import com.insurance.service.UserService;
import com.opensymphony.xwork2.ActionSupport;

public class LoginAction extends ActionSupport{
	 
	private static final long serialVersionUID = -4036982555290451147L;
		private String username;
	    private String password;
	 
	    
	    public String logout() {
		    HttpSession session = ServletActionContext.getRequest().getSession();
		    session.invalidate();

		    return "success";  
		}
	
	@Autowired
	UserService userService;
	
	public String login() {
		
		User user = userService.login(username,password);
		
		if(user!=null) {
			
			Map<String,Object> session = ServletActionContext.getContext().getSession();
			
			session.put("user", user);
			session.put("role", user.getRole());
			
			
			if ("ADJUSTER".equals(user.getRole())) {
			    return "adjusterDashboard";
			} else {
			    return "customerDashboard";
			} 
			
		
		}
		else {
			addActionError("Invalid Username or Password");
			return INPUT;
		}
			
			
		}
		
	

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
   
	public UserService getUserService() {
		return userService;
	}
	public void setUserService(UserService userService) {
		this.userService = userService;
	}

}
		
	
	
	

