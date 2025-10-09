package com.store.online;

import com.store.online.model.Coffee;
import com.store.online.model.Drink;
import com.store.online.model.Tea;
import com.store.online.model.enumeration.*;
import com.store.online.model.enumeration.Package;
import com.store.online.service.DrinkService;
import com.store.online.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

@Service
public class AdminMenu {
    Scanner scanner = new Scanner(System.in);
    DrinkService drinkService;
    OrderService orderService;

    @Autowired
    public AdminMenu(DrinkService drinkService, OrderService orderService) {
        this.drinkService = drinkService;
        this.orderService = orderService;
    }

    public void processAdmin(AnnotationConfigApplicationContext context) {
        while (true) {
            chooseAction();
        }
    }

    public void chooseAction() {
        while (true) {
            System.out.println("Choose an action: ");
            System.out.println("  Working with drinks:\n    1) Add drink\n    2) Delete drink\n    3) Show all drinks\n  Working with orders:\n    4) Show all orders\n    5) Change order's status\n  Another\n    6) Exit");
            try {
                int choice = scanner.nextInt();
                if (choice == 1) {
                    addDrink();
                    continue;
                } else if (choice == 2) {
                    removeDrink();
                } else if (choice == 3) {
                    drinkService.showDrinks();
                } else if (choice == 4) {
                    orderService.showOrders();
                } else if (choice == 5) {
                    changeStatus();
                } else if (choice == 6) {
                    System.out.println("Session is over");
                    System.exit(0);
                } else {
                    System.out.println("Wrong number. Try again: ");
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong format. Try again: ");
                scanner.nextLine();
            }
        }
    }

    public void inputMainDrink(Drink drink) {
        while (true) {
            System.out.println("Enter information about new drink. ");
            try {
                System.out.println("Enter name: ");
                scanner.nextLine();
                drink.setName(scanner.nextLine());
                System.out.println("Enter price: ");
                drink.setPrice(scanner.nextBigDecimal());
                System.out.println("Enter weight: ");
                drink.setWeight(scanner.nextFloat());
                scanner.nextLine();
                System.out.println("Enter manufacturer: ");
                System.out.println("Available manufacturers: " + Arrays.toString(Manufacturer.values()));
                drink.setManufacturer(Manufacturer.valueOf(scanner.nextLine().trim().toUpperCase()));
                System.out.println("Enter country: ");
                System.out.println("Available countries: " + Arrays.toString(Country.values()));
                drink.setCountry(Country.valueOf(scanner.nextLine().trim().toUpperCase()));
                System.out.println("Enter package: ");
                System.out.println("Available packages: " + Arrays.toString(Package.values()));
                drink.setaPackage(Package.valueOf(scanner.nextLine().trim().toUpperCase()));
                return;
            } catch (Exception e) {
                System.out.println("Wrong format. Try again: ");
                scanner.nextLine();
            }
        }
    }
    
    public void addDrink() {
        System.out.println("Choose type of drink:\n  1) Tea\n  2) Coffee");
        int type = 0;
        Drink drink = null;
        while (true) {
            try {
                type = scanner.nextInt();
                if (type == 1) {
                    drink = new Tea();
                    break;
                } else if (type == 2) {
                    drink = new Coffee();
                    break;
                } else {
                    System.out.println("Wrong number. Try again: ");
                    scanner.nextLine();
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong format. Try again: ");
                scanner.nextLine();
            }
        }

        inputMainDrink(drink);

        if (type == 1) {
            Tea tea = (Tea) drink;
            while (true) {
                try {
                    System.out.println("Enter tea type: ");
                    System.out.println("Available tea types: " + Arrays.toString(TeaType.values()));
                    tea.setTeaType(TeaType.valueOf(scanner.nextLine().trim().toUpperCase()));
                    System.out.println("Enter aroma: ");
                    System.out.println("Available aromas: " + Arrays.toString(Aroma.values()));
                    tea.setAroma(Aroma.valueOf(scanner.nextLine().trim().toUpperCase()));
                    System.out.println("The drink creation is completed.");
                    System.out.println(tea);
                    System.out.println("Finish adding the drink?\n  1) Yes\n  2) No");
                    int choice = scanner.nextInt();
                    if (choice == 1) {
                        drinkService.addDrink(tea);
                        System.out.println("Drink " + tea.getName() +" added successfully.");
                        return;
                    } else if (choice == 2) {
                        System.out.println("Drink " + tea.getName() + " was not added.");
                        return;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Wrong format. Try again: ");
                    scanner.nextLine();
                }
            }
        } else {
            Coffee coffee = (Coffee) drink;
            while (true) {
                try {
                    System.out.println("Enter coffee types: ");
                    System.out.println("Available Coffee Type: " + Arrays.toString(CoffeeType.values()));
                    coffee.setCoffeeType(CoffeeType.valueOf(scanner.nextLine().trim().toUpperCase()));
                    System.out.println("Enter roastings: ");
                    System.out.println("Available roasting: " + Arrays.toString(Roasting.values()));
                    coffee.setRoasting(Roasting.valueOf(scanner.nextLine().trim().toUpperCase()));
                    System.out.println("The drink creation is completed.");
                    System.out.println(coffee);
                    System.out.println("Finish adding the drink?\n  1) Yes\n  2) No");
                    int choice = scanner.nextInt();
                    if (choice == 1) {
                        drinkService.addDrink(coffee);
                        System.out.println("Drink " + coffee.getName() +" added successfully.");
                        return;
                    } else if (choice == 2) {
                        System.out.println("Drink " + coffee.getName() + " was not added.");
                        return;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Wrong format. Try again: ");
                    scanner.nextLine();
                }
            }
        }
    }

    public void removeDrink() {
        drinkService.showDrinks();
        int choice = -1;
        while (true) {
            System.out.println("Select the number of the drink to delete: ");

            try {
                choice = scanner.nextInt() - 1;
                if (choice >= drinkService.getDrinks().size() || choice < 0) {
                    System.out.println("Wrong index. Try again: ");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong format. Try again: ");
                scanner.nextLine();
            }
        }
        drinkService.removeDrink(choice);
        System.out.println("Drink removed successfully.");
    }

    public void changeStatus() {
        int choice = 0;
        while (true) {
            System.out.println("Select order number to change status: ");
            orderService.showOrders();

            try {
                choice = scanner.nextInt() - 1;
                if (choice < 0 || choice >= orderService.getOrders().size()) {
                    System.out.println("Wrong index. Try again: ");
                    continue;
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong format. Try again: ");
                scanner.nextLine();
                continue;
            }
        }

        while (true) {
            System.out.println("Selected order: ");
            System.out.println(orderService.getOrders().get(choice));
            System.out.println("  1) Cancel the order\n  2) Update status");
            int option = 0;
            try {
                option = scanner.nextInt();
                if (option == 1) {
                    if (orderService.getOrders().get(choice).getStatus() == Status.CANSEL) {
                        System.out.println("Order already canceled.");
                        return;
                    }
                    orderService.canсelOrder(choice);
                    System.out.println("The order of " + orderService.getOrders().get(choice).getUser() + " was cancelled.");
                    orderService.showOrders();
                    return;
                } else if (option == 2) {
                    if (orderService.getOrders().get(choice).getStatus() == Status.CANSEL) {
                        System.out.println("Order already canceled.");
                        return;
                    }
                    if (orderService.getOrders().get(choice).getStatus() == Status.DONE) {
                        System.out.println("The work on the order is completed.");
                        return;
                    }
                    orderService.changeStatus(choice, orderService.getOrders().get(choice).getStatus());
                    System.out.println("New status set: ");
                    orderService.getOrders().get(choice);
                    return;
                } else {
                    System.out.println("Wrong index. Try again: ");
                }
            } catch (InputMismatchException e) {
                System.out.println("Wrong format. Try again: ");
                scanner.nextLine();
            }
        }
    }
}



