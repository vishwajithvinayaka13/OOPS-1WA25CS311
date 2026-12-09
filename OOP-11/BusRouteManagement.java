// Develop a Java program to simulate a Bus Route Management System using a LinkedList. Use the LinkedList collection to maintain the sequence of bus stops in a route. Implement operations to add new bus stops at the beginning, end, or a specified position in the route, remove a bus stop based on the stop name or position, search for a particular bus stop, and display the complete list of bus stops in the order of the route. Display appropriate messages for successful addition, deletion, or when a specified bus stop is not found.

import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> busRoute = new LinkedList<>();

        System.out.println("--- Bus Route Management System using LinkedList ---");

        while (true) {
            System.out.println("\nOperations Menu:");
            System.out.println("1. Add bus stop at the beginning");
            System.out.println("2. Add bus stop at the end");
            System.out.println("3. Add bus stop at a specified position");
            System.out.println("4. Remove bus stop by name");
            System.out.println("5. Remove bus stop by position");
            System.out.println("6. Search for a bus stop");
            System.out.println("7. Display complete bus route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: {
                    System.out.print("Enter bus stop to add at beginning: ");
                    String stop = sc.nextLine();
                    busRoute.addFirst(stop);
                    System.out.println("Bus stop added successfully!");
                    break;
                }
                case 2: {
                    System.out.print("Enter bus stop to add at end: ");
                    String stop = sc.nextLine();
                    busRoute.addLast(stop);
                    System.out.println("Bus stop added successfully!");
                    break;
                }
                case 3: {
                    System.out.print("Enter bus stop to add: ");
                    String stop = sc.nextLine();
                    System.out.print("Enter position to add (0-indexed): ");
                    int position = sc.nextInt();
                    if (position >= 0 && position <= busRoute.size()) {
                        busRoute.add(position, stop);
                        System.out.println("Bus stop added successfully!");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;
                }
                case 4: {
                    System.out.print("Enter bus stop to remove: ");
                    String stop = sc.nextLine();
                    boolean removed = busRoute.remove(stop);
                    if (removed) {
                        System.out.println("Bus stop removed successfully!");
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;
                }
                case 5: {
                    System.out.print("Enter position of bus stop to remove (0-indexed): ");
                    int position = sc.nextInt();
                    if (position >= 0 && position < busRoute.size()) {
                        busRoute.remove(position);
                        System.out.println("Bus stop removed successfully!");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;
                }
                case 6: {
                    System.out.print("Enter bus stop to search: ");
                    String stop = sc.nextLine();
                    int index = busRoute.indexOf(stop);
                    if (index != -1) {
                        System.out.println("Bus stop found at position " + index);
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;
                }
                case 7: {
                    if (busRoute.isEmpty()) {
                        System.out.println("Bus route is empty!");
                    } else {
                        System.out.println("\n--- Complete Bus Route ---");
                        for (int i = 0; i < busRoute.size(); i++) {
                            System.out.println(i + ". " + busRoute.get(i));
                        }
                    }
                    break;
                }
                case 8: {
                    System.out.println("Exiting the application. Goodbye!");
                    sc.close();
                    return;
                }
                default: {
                    System.out.println("Invalid choice! Please try again.");
                }
            }
        }
    }
}