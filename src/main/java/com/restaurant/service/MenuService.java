package com.restaurant.service;

import com.restaurant.dao.MenuDAO;
import com.restaurant.model.Menu;
import java.util.List;

public class MenuService {
    private MenuDAO menuDAO;

  
    public void setMenuDAO(MenuDAO menuDAO) {
        this.menuDAO = menuDAO;
    }

    public void addMenu(Menu menu) {
        menuDAO.save(menu);
    }

    public Menu getMenu(int id) {
        return menuDAO.getById(id);
    }

    public List<Menu> getAllMenus() {
        return menuDAO.getAll();
    }

    public void updateMenu(Menu menu) {
        menuDAO.update(menu);
    }

    public void deleteMenu(int id) {
        menuDAO.delete(id);
    }
}
