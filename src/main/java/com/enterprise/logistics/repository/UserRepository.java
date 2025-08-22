package com.enterprise.logistics.repository;

import com.enterprise.logistics.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class UserRepository {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    public void save(User user) {
        getCurrentSession().save(user);
    }
    
    public User findById(Long id) {
        return getCurrentSession().get(User.class, id);
    }
    
    public User findByUsername(String username) {
        return getCurrentSession()
            .createQuery("FROM User WHERE username = :username", User.class)
            .setParameter("username", username)
            .uniqueResult();
    }
    
    public List<User> findAll() {
        return getCurrentSession()
            .createQuery("FROM User", User.class)
            .list();
    }
    
    public void delete(User user) {
        getCurrentSession().delete(user);
    }
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
}