package com.insurance.service;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insurance.dao.UserDAO;
import com.insurance.model.User;
import com.insurance.util.PasswordUtil;
import com.insurance.util.Util;


@Service
public class UserService {
	
	@Autowired
	private UserDAO userDAO;
	
	public void register(User user) {
		Session session= Util.getSessionFactory().openSession();
		Transaction tx=null;
		try {
            tx = session.beginTransaction();
            user.setPassword(PasswordUtil.encrypt(user.getPassword()));
            userDAO.save(session, user);
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
	}
	
//	public User login(String username, String password) {
//		
//		Session session = Util.getSessionFactory().openSession();
//        Transaction tx = null;
//        User user = null;
//
//        try {
//            tx = session.beginTransaction();
//
//            user = userDAO.login(session, username, password);
//
//            tx.commit();
//        } catch (Exception e) {
//            if (tx != null) tx.rollback();
//            e.printStackTrace();
//        } finally {
//            session.close();
//        }
//
//        return user;
//	}
	
	public User login(String username, String password) {
        User user = userDAO.findByUsername(username);

        if (user != null && PasswordUtil.verify(password, user.getPassword())) {
            System.out.println("Login Success: " + username);
            return user;
        }

        System.out.println("Login Failed: " + username);
        return null;
    }

}
