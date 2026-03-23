package com.insurance.action;

import org.springframework.beans.factory.annotation.Autowired;

import com.insurance.model.User;
import com.insurance.service.UserService;
import com.opensymphony.xwork2.ActionSupport;

public class RegisterAction extends ActionSupport{
	
	private static final long serialVersionUID = 1525599308179403760L;
	private String username;
    private String password;
    private String fullName;
    private String confirmPassword;
    

	@Autowired
	UserService userService;
	
public String register() {
		
		User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setFullName(fullName);
        user.setRole("ADJUSTER"); 
        
        userService.register(user);
        

        addActionMessage("Registration successful! Please login.");
        return "login";
			
			
		}
	@Override
    public void validate() {

        if (username == null || username.trim().isEmpty()) {
            addFieldError("username", "Username is required");
        }

        if (password == null || password.trim().isEmpty()) {
            addFieldError("password", "Password is required");
        }
        
        if (password.length()<8) {
            addFieldError("password", "Password is less than 8 characters");
        }
        if (!password.equals(confirmPassword)) {
        	addFieldError("password", "Passwords Don't match");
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
	    public String getFullName() {
			return fullName;
		}
		public void setFullName(String fullName) {
			this.fullName = fullName;
		}
		public String getConfirmPassword() {
			return confirmPassword;
		}
		public void setConfirmPassword(String confirmPassword) {
			this.confirmPassword = confirmPassword;
		}
		public UserService getUserService() {
			return userService;
		}
		public void setUserService(UserService userService) {
			this.userService = userService;
		}

	}
	

