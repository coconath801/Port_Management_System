import java.util.ArrayDeque;
import java.util.Scanner;


class Container {
    private String id;
    private String description;
    private String weight;

    public Container(String id, String description, String weight) {
        this.id = id;
        this.description = description;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return id + " | " + description + " | " + weight;
    }
}

class Ship {
    private String name;
    private String captain;

    public Ship(String name, String captain) {
        this.name = name;
        this.captain = captain;
    }

    @Override
    public String toString() {
        return name + " | Capt. " + captain;
    }
}


public class PortManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayDeque<Container> containerStack = new ArrayDeque<>();
        ArrayDeque<Ship> shipQueue = new ArrayDeque<>();

        int choice;
        do {
            System.out.println("\n=== Port Container Management System ===");
            System.out.println("[1] Store container (push)");
            System.out.println("[2] View port containers");
            System.out.println("[3] Register arriving ship (enqueue)");
            System.out.println("[4] View waiting ships");
            System.out.println("[5] Load next ship (pop container + poll ship)");
            System.out.println("[0] Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: // Store container
                    System.out.print("Enter Container ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter Weight: ");
                    String weight = sc.nextLine();
                    Container c = new Container(id, desc, weight);
                    containerStack.push(c);
                    System.out.println("\nStored: " + c);
                    break;

                case 2: // View port containers
                    if (containerStack.isEmpty()) {
                        System.out.println("\nNo containers in port.");
                    } else {
                        System.out.println("\nTOP →");
                        for (Container cont : containerStack) {
                            System.out.println(cont);
                        }
                        System.out.println("← BOTTOM");
                    }
                    break;

                case 3: // Register arriving ship
                    System.out.print("Enter Ship Name: ");
                    String shipName = sc.nextLine();
                    System.out.print("Enter Captain Name: ");
                    String captain = sc.nextLine();
                    Ship s = new Ship(shipName, captain);
                    shipQueue.offer(s);
                    System.out.println("\nRegistered: " + s);
                    break;

                case 4: // View waiting ships
                    if (shipQueue.isEmpty()) {
                        System.out.println("\nNo ships waiting.");
                    } else {
                        System.out.println("\nFRONT →");
                        for (Ship ship : shipQueue) {
                            System.out.println(ship);
                        }
                        System.out.println("← REAR");
                    }
                    break;

                case 5: // Load next ship
                    if (containerStack.isEmpty() || shipQueue.isEmpty()) {
                        System.out.println("\nCannot load: Either no containers or no ships.");
                    } else {
                        Container loadedContainer = containerStack.pop();
                        Ship nextShip = shipQueue.poll();
                        System.out.println("\nLoaded: " + loadedContainer + " → " + nextShip);
                        System.out.println("Remaining containers: " + containerStack.size());
                        System.out.println("Remaining ships waiting: " + shipQueue.size());
                    }
                    break;

                case 0:
                    System.out.println("\nExiting program...");
                    break;

                default:
                    System.out.println("\nInvalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
