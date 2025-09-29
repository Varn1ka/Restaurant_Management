package com.restaurant.app;

import com.restaurant.model.Menu;
import com.restaurant.service.MenuService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class MenuApp {
    public static void main(String[] args) {
        System.out.println("🚀 App Started");
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");
        MenuService menuService = context.getBean(MenuService.class);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Restaurant Menu Management ====");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View All Menu Items");
            System.out.println("3. Update Menu Item");
            System.out.println("4. Delete Menu Item");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

           
            int choice;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); 
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); 
                continue;
            }

            switch (choice) {
                case 1:
                    Menu m = new Menu();
                    System.out.print("Enter name: ");
                    m.setName(sc.nextLine()); 
                    System.out.print("Enter price: ");
                    m.setPrice(sc.nextDouble());
                    sc.nextLine(); 
                    System.out.print("Enter category: ");
                    m.setCategory(sc.nextLine()); 
                    m.setAvailable(true);
                    menuService.addMenu(m);
                    System.out.println("Item added!");
                    break;

                case 2:
                    menuService.getAllMenus().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 
                    Menu updateItem = menuService.getMenu(id);
                    if (updateItem != null) {
                        System.out.print("New name: ");
                        updateItem.setName(sc.nextLine());
                        System.out.print("New price: ");
                        updateItem.setPrice(sc.nextDouble());
                        sc.nextLine(); 
                        System.out.print("New category: ");
                        updateItem.setCategory(sc.nextLine());
                        menuService.updateMenu(updateItem);
                        System.out.println("Updated!");
                    } else {
                        System.out.println("Item not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    sc.nextLine(); 
                    menuService.deleteMenu(delId);
                    System.out.println("Deleted!");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

