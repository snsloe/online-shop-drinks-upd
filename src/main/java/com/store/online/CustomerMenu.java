package com.store.online;

import com.store.online.model.Address;
import com.store.online.model.CartItem;
import com.store.online.model.Order;
import com.store.online.model.User;
import com.store.online.model.enumeration.Country;
import com.store.online.service.DrinkService;
import com.store.online.service.OrderService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

@Component
public class CustomerMenu {


    public Address enterAddress(Address address, Scanner scanner) {
        while (true) {
            try {
                scanner.nextLine();

                System.out.println("Country: ");
                address.setCountry(Country.valueOf(scanner.nextLine().trim().toUpperCase()));
                System.out.println("Region: ");
                address.setRegion(scanner.nextLine());
                System.out.println("City: ");
                address.setCity(scanner.nextLine());
                System.out.println("Street: ");
                address.setStreet(scanner.nextLine());
                System.out.println("House: ");
                address.setHouse(scanner.nextLine());
                return address;
            } catch (Exception e) {
                System.out.println("Incorrect format is entered. Try again.");
                scanner.nextLine();
            }
        }
    }

    public void processCustomer(AnnotationConfigApplicationContext context, Scanner scanner, User user) {
        System.out.println("Create order. First enter your address: ");
        Address address = context.getBean(Address.class);
        address = enterAddress(address, scanner);
        OrderService orderService = context.getBean(OrderService.class);
        DrinkService drinkService = context.getBean(DrinkService.class);
        Order order = orderService.createOrder(user, address);
        while (true) {
            CartItem cartItem = context.getBean(CartItem.class);
            System.out.println("Choose items: ");
            drinkService.showDrinks();
            Integer indexItem = scanner.nextInt();
            System.out.println("Enter quantity: ");
            Short countItem = scanner.nextShort();
            //System.out.println();
            if (indexItem >= 1 && indexItem <= drinkService.getDrinks().size() && countItem >= 1) {
                cartItem.setDrink(drinkService.getDrinks().get(indexItem - 1));
                cartItem.setCount(countItem);
                System.out.println(cartItem.toString());
                System.out.println("Save your choice?\n 1) yes\n 2) no\n");
                if (scanner.nextInt() == 1) {
                    order.addItem(cartItem);
                    System.out.println("Item added in order.");
                }
                System.out.println(" 1) Continue product selection\n 2) Finish the order\n");
                int choice = scanner.nextInt();
                if (choice == 1) {

                } else if (choice == 2) {
                    System.out.println(order.toString());
                    break;
                } else {
                    System.out.println("Wrong number. Try again.");
                }

            } else {
                System.out.println("Wrong number. Try again.");
            }
        }
        System.out.println("Create new order? \n  1) Yes\n  2) No - exit");
        while (true) {
            try {
                if (scanner.nextInt() == 1) {
                    processCustomer(context, scanner, user);
                } else {
                    System.out.println("Session is over");
                    System.exit(0);
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong format. Try again.");
                scanner.nextLine();
            }
        }

    }
}
