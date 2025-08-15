import java.time.LocalDate;
import java.util.PriorityQueue;
import java.util.Scanner;

// Event class (Stores event data)
class Event implements Comparable<Event> {
    String name;
    LocalDate date;
    String description;

    public Event(String name, LocalDate date, String description) {
        this.name = name;
        this.date = date;
        this.description = description;
    }

    // Compare by date for PriorityQueue
    @Override
    public int compareTo(Event other) {
        return this.date.compareTo(other.date);
    }
}

public class EventReminder {
    // PriorityQueue to store events in sorted order
    PriorityQueue<Event> eventQueue = new PriorityQueue<>();

    // Add a new event
    public void addEvent(String name, LocalDate date, String description) {
        Event e = new Event(name, date, description);
        eventQueue.add(e);
        System.out.println("✅ Event added successfully!");
    }

    // Show all events in order of date
    public void showEvents() {
        if (eventQueue.isEmpty()) {
            System.out.println("⚠ No events found!");
            return;
        }
        System.out.println("\n📅 Upcoming Events:");
        for (Event e : eventQueue) {
            System.out.println(e.date + " - " + e.name + " : " + e.description);
        }
    }

    // Show the next upcoming event
    public void nextEvent() {
        Event e = eventQueue.peek();
        if (e == null) {
            System.out.println("⚠ No upcoming events!");
        } else {
            System.out.println("\n⏳ Next Event:");
            System.out.println(e.date + " - " + e.name + " : " + e.description);
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EventReminder reminder = new EventReminder();

        while (true) {
            System.out.println("\n===== Event Reminder Menu =====");
            System.out.println("1. Add Event");
            System.out.println("2. Show All Events");
            System.out.println("3. Show Next Event");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter Event Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Event Date (YYYY-MM-DD): ");
                LocalDate date = LocalDate.parse(sc.nextLine());
                System.out.print("Enter Description: ");
                String desc = sc.nextLine();
                reminder.addEvent(name, date, desc);
            } 
            else if (choice == 2) {
                reminder.showEvents();
            } 
            else if (choice == 3) {
                reminder.nextEvent();
            } 
            else if (choice == 4) {
                System.out.println("👋 Exiting...");
                break;
            } 
            else {
                System.out.println("❌ Invalid choice! Try again.");
            }
        }
        sc.close();
    }
}
