package RestaurantBooking;

import java.io.*;
import java.util.*;

class Slot {
    String time;
    boolean isBooked;
    String customerName;

    Slot(String time, boolean isBooked, String customerName) {
        this.time = time;
        this.isBooked = isBooked;
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return time + "," + isBooked + "," + customerName;
    }
}

public class restaurantBooking {
    static Scanner sc = new Scanner(System.in);
    static String fileName = "slots.txt";
    static Slot[] slots;

    public static void main(String[] args) throws IOException {
        loadSlots(); // read or create default slots

        while (true) {
          System.out.println("\n1. View Slots\n2. Book Slot\n3. Cancel Booking\n4. Exit\n5. Reset All Bookings");

            System.out.print("Choose: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Enter a valid number!");
                sc.nextLine();
                continue;
            }
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewSlots();
                    break;
                case 2:
                    bookSlot();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    System.exit(0);
                case 5:
                    searchBooking();
                    break;
                case 6: resetBookings(); 
                      break; 
               
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void loadSlots() throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            PrintWriter pw = new PrintWriter(file);
            pw.println("12:00 PM - 1:00 PM,false,");
            pw.println("1:00 PM - 2:00 PM,false,");
            pw.println("2:00 PM - 3:00 PM,false,");
           
            pw.close();
        }

        BufferedReader br = new BufferedReader(new FileReader(fileName));
        List<Slot> temp = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",", 3);
            if (parts.length < 3) continue;
            temp.add(new Slot(parts[0], Boolean.parseBoolean(parts[1]), parts[2]));
        }
        br.close();

        // convert List to array
        slots = new Slot[temp.size()];
        slots = temp.toArray(slots);
    }

    static void saveSlots() throws IOException {
        PrintWriter pw = new PrintWriter(fileName);
        for (Slot s : slots) {
            pw.println(s);
        }
        pw.close();
    }

    static void viewSlots() {
        System.out.println("\nAvailable Slots:");
        for (int i = 0; i < slots.length; i++) {
            String status = slots[i].isBooked ? "Booked by " + slots[i].customerName : "Available";
            System.out.println((i + 1) + ". " + slots[i].time + " - " + status);
        }
    }

    static void bookSlot() throws IOException {
        viewSlots();
        System.out.print("Enter slot number to book: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > slots.length) {
            System.out.println("Invalid slot!");
            return;
        }

        Slot s = slots[num - 1];
        if (s.isBooked) {
            System.out.println("Slot already booked!");
        } else {
            System.out.print("Enter your name: ");
            s.customerName = sc.nextLine();
            s.isBooked = true;
            saveSlots();
            System.out.println("Slot booked successfully!");
        }
    }

    static void cancelBooking() throws IOException {
        viewSlots();
        System.out.print("Enter slot number to cancel: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > slots.length) {
            System.out.println("Invalid slot!");
            return;
        }

        Slot s = slots[num - 1];
        if (!s.isBooked) {
            System.out.println("Slot is not booked!");
        } else {
            s.isBooked = false;
            s.customerName = "";
            saveSlots();
            System.out.println("Booking cancelled successfully!");
            System.out.println("5. Search Booking");
             }
        
    }
    static void resetBookings() throws IOException {
        for (Slot s : slots) {
            s.isBooked = false;
            s.customerName = "";
        }
        saveSlots();
        System.out.println("All bookings have been reset!");
    }

            static void searchBooking() {
                System.out.print("Enter customer name to search: ");
                String name = sc.nextLine().trim();

                boolean found = false;
                for (int i = 0; i < slots.length; i++) {
                    if (slots[i].isBooked && slots[i].customerName.equalsIgnoreCase(name)) {
                        System.out.println(name + " has booked slot: " + slots[i].time);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println(name + " has no bookings.");
                }
            }


        
    }






