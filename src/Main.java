import java.util.*;

public class Main {

    // Queue representing the cafeteria line (front = next to serve)
    static ArrayDeque<String> line = new ArrayDeque<>();

    // Stores arrival time for each person
    static HashMap<String, Integer> arrival = new HashMap<>();

    // Current logical time (in minutes)
    static int currentTime = 0;

    // Total accumulated waiting time
    static long totalWait = 0;

    // Number of people served
    static int servedCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Print available commands at program start
        printHelp();

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine().trim();

            // Skip empty input
            if (input.isEmpty()) continue;

            String[] parts = input.split(" ");
            String cmd = parts[0].toUpperCase(); // commands are case-insensitive

            switch (cmd) {

                case "HELP":
                    printHelp();
                    break;

                case "ARRIVE":
                    // Validate input and name format
                    if (parts.length != 2 || !validName(parts[1])) {
                        System.out.println("Invalid name");
                        break;
                    }
                    arrive(parts[1]);
                    break;

                case "VIP_ARRIVE":
                    if (parts.length != 2 || !validName(parts[1])) {
                        System.out.println("Invalid name");
                        break;
                    }
                    vipArrive(parts[1]);
                    break;

                case "SERVE":
                    serve();
                    break;

                case "LEAVE":
                    if (parts.length != 2) {
                        System.out.println("Invalid command");
                        break;
                    }
                    leave(parts[1]);
                    break;

                case "PEEK":
                    peek();
                    break;

                case "SIZE":
                    System.out.println("Size: " + line.size());
                    break;

                case "PRINT":
                    System.out.println("Line (front -> back): " + line);
                    break;

                case "TICK":
                    if (parts.length != 2) {
                        System.out.println("Invalid command");
                        break;
                    }
                    tick(parts[1]);
                    break;

                case "STATS":
                    stats();
                    break;

                case "EXIT":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Unknown command");
            }
        }
    }

    // Prints list of available commands
    static void printHelp() {
        System.out.println("Commands:");
        System.out.println("HELP");
        System.out.println("ARRIVE <name>");
        System.out.println("VIP_ARRIVE <name>");
        System.out.println("SERVE");
        System.out.println("LEAVE <name>");
        System.out.println("PEEK");
        System.out.println("SIZE");
        System.out.println("PRINT");
        System.out.println("TICK <minutes>");
        System.out.println("STATS");
        System.out.println("EXIT");
    }

    // Validates name (must be non-empty and contain no spaces)
    static boolean validName(String name) {
        return !name.isEmpty() && !name.contains(" ");
    }

    // Handles normal arrival (added to the end of the queue)
    static void arrive(String name) {
        if (arrival.containsKey(name)) {
            System.out.println("Name already in system");
            return;
        }

        line.addLast(name);
        arrival.put(name, currentTime);

        System.out.println(name + " arrived at time " + currentTime +
                ". Line size = " + line.size());
    }

    // Handles VIP arrival (added to the front of the queue)
    static void vipArrive(String name) {
        if (arrival.containsKey(name)) {
            System.out.println("Name already in system");
            return;
        }

        line.addFirst(name);
        arrival.put(name, currentTime);

        System.out.println("VIP " + name + " arrived at time " + currentTime +
                " (front). Line size = " + line.size());
    }

    // Serves the next person in line
    static void serve() {
        if (line.isEmpty()) {
            System.out.println("No one to serve.");
            return;
        }

        String name = line.removeFirst();

        // Calculate waiting time
        int wait = currentTime - arrival.get(name);

        totalWait += wait;
        servedCount++;

        arrival.remove(name);

        System.out.println("Served: " + name + " (waited " + wait + " min).");
    }

    // Removes a specific person from the queue
    static void leave(String name) {
        if (!line.removeFirstOccurrence(name)) {
            System.out.println("Not found");
            return;
        }

        arrival.remove(name);

        System.out.println(name + " left the line voluntarily. Line size = " + line.size());
    }

    // Shows the next person to be served
    static void peek() {
        if (line.isEmpty()) {
            System.out.println("Line is empty.");
        } else {
            System.out.println("Next: " + line.peekFirst());
        }
    }

    // Advances logical time
    static void tick(String val) {
        try {
            int minutes = Integer.parseInt(val);

            if (minutes < 0) {
                System.out.println("Invalid time");
                return;
            }

            currentTime += minutes;

            System.out.println("Time advanced by " + minutes +
                    " minutes. Current time = " + currentTime);

        } catch (Exception e) {
            System.out.println("Invalid number");
        }
    }

    // Prints statistics
    static void stats() {
        if (servedCount == 0) {
            System.out.println("Served count = 0, Avg wait = 0.00 min.");
        } else {
            double avg = (double) totalWait / servedCount;

            System.out.printf("Served count = %d, Avg wait = %.2f min.%n",
                    servedCount, avg);
        }
    }
}