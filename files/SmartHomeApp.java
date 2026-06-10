import java.util.Scanner;

public class SmartHomeApp {

    static Scanner scanner = new Scanner(System.in);

    static Device[] devices = {
        new Light("Living Room"), new Light("Bedroom"),
        new Fan("Bedroom"), new Fan("Hall"), new Light("Kitchen")
    };

    public static void main(String[] args) {
        System.out.println("=== Smart Home Automation System ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Show status\n2. Turn ON device\n3. Turn OFF device");
            System.out.println("4. Turn ON all\n5. Turn OFF all\n6. Set fan speed\n7. Exit");
            System.out.print("Choice: ");
            int choice = readInt();
            switch (choice) {
                case 1 -> showStatus();
                case 2 -> { showList(); System.out.print("Device no: "); int i = readIndex(); if (i != -1) devices[i].turnOn(); }
                case 3 -> { showList(); System.out.print("Device no: "); int i = readIndex(); if (i != -1) devices[i].turnOff(); }
                case 4 -> { for (Device d : devices) d.turnOn(); }
                case 5 -> { for (Device d : devices) d.turnOff(); }
                case 6 -> setFanSpeed();
                case 7 -> { System.out.println("Goodbye!"); running = false; }
                default -> System.out.println("Enter 1-7.");
            }
        }
        scanner.close();
    }

    static void showStatus() {
        System.out.println("\n--- Device Status ---");
        for (int i = 0; i < devices.length; i++) {
            System.out.print("[" + (i + 1) + "] ");
            devices[i].displayStatus();
        }
    }

    static void showList() {
        for (int i = 0; i < devices.length; i++)
            System.out.println("[" + (i + 1) + "] " + devices[i].getDeviceName());
    }

    static int readInt() {
        try { return Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("Invalid input."); return -1; }
    }

    static int readIndex() {
        int n = readInt();
        if (n < 1 || n > devices.length) { System.out.println("Out of range."); return -1; }
        return n - 1;
    }

    static void setFanSpeed() {
        System.out.println("\nFans:");
        for (int i = 0; i < devices.length; i++)
            if (devices[i] instanceof Fan) System.out.println("[" + (i + 1) + "] " + devices[i].getDeviceName());
        System.out.print("Choose fan: ");
        int idx = readIndex();
        if (idx == -1 || !(devices[idx] instanceof Fan)) { System.out.println("Not a fan."); return; }
        System.out.print("Speed (1-3): ");
        ((Fan) devices[idx]).setSpeed(readInt());
    }
}
