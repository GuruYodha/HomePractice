package com.insurance.Interceptor;

import java.util.Map;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

public class RoleInterceptor extends AbstractInterceptor{

	private static final long serialVersionUID = -769278035988795723L;
	private String allowedRole;
	
	 public void setAllowedRole(String allowedRole) {
	        this.allowedRole = allowedRole;
	    }
	 
	@Override
	public String intercept(ActionInvocation invocation) throws Exception {
		
		  Map<String,Object> session=ServletActionContext.getContext().getSession();

		  String role=(String) session.get("role");
		  
		  if (role == null) {
	            return "login";
	        }

	        if (!role.equals(allowedRole)) {
	            return "unauthorized"; 
	        }

	        return invocation.invoke(); 
	    }
		   
	}


