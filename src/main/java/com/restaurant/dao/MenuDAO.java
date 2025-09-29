package com.restaurant.dao;

import com.restaurant.model.Menu;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class MenuDAO {

    private SessionFactory sessionFactory;

   
    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    private Session getSession() {
        return sessionFactory.openSession(); 
    }

    public void save(Menu menu) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.save(menu);
        tx.commit();
        session.close();
    }

    public List<Menu> getAll() {
        Session session = getSession();
        List<Menu> list = session.createQuery("from Menu").list();
        session.close();
        return list;
    }

    public Menu getById(int id) {
        Session session = getSession();
        Menu menu = session.get(Menu.class, id);
        session.close();
        return menu;
    }

    public void update(Menu menu) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        session.update(menu);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
        Menu menu = session.get(Menu.class, id);
        if (menu != null) {
            session.delete(menu);
        }
        tx.commit();
        session.close();
    }
}




