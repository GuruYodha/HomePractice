package com.insurance.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.insurance.model.User;

import com.insurance.util.Util;

@Repository
public class UserDAO {
	

    
    public void save(Session session,User user) {
        session.save(user);
    }

    
    public User findByUsername(String username) {
        Session session = Util.getSessionFactory().openSession();

        User user = session.createQuery(
            "FROM User WHERE username = :uname", User.class)
            .setParameter("uname", username)
            .uniqueResult();

        session.close();
        return user;
    }
    
    
    public User login(Session session,String username, String password) {
    	
    	
        String hql = "FROM User WHERE username = :username AND password = :password";

        return (User) session.createQuery(hql)
                .setParameter("username", username)
                .setParameter("password", password)
                .uniqueResult();
}
}