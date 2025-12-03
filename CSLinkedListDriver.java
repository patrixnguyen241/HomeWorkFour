// CSLinkedListDriver.java
// Starter file for the Linked List portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runLL3_CourseWaitlist).

import java.util.Comparator;

public class CSLinkedListDriver {

    public static void main(String[] args) {
        // Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runLL1_Playlist();
        //runLL2_TodoList();
        //runLL3_CourseWaitlist();
        //runLL4_TextEditorLines();
        //runLL5_RecentlyContacted();
        //runLL6_ShoppingListAddAfter();
        //runLL7_BusRouteStops();
        //runLL8_EventScheduleSorted();
        //runLL9_BugTrackerRemoveById();
        //runLL10_PlaylistShuffleCopy();
    }

    // 🔹 Helper to print any CSLinkedList with indices
    private static <E> void printList(CSLinkedList<E> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + ": " + list.get(i));
        }
    }

    // LL1 – Music Playlist Manager
    private static void runLL1_Playlist() {
        // 1. Create the playlist
        CSLinkedList<String> playlist = new CSLinkedList<>();

        System.out.println("=== Creating Playlist ===");

        // 2. Add several songs to the end
        playlist.add("Cliche");
        playlist.add("Sienna");
        playlist.add("Poster Boy");
        playlist.add("Careless Whisper");

        System.out.println("After adding initial songs:");
        printList(playlist);

        // 3. Insert a new song at index 0 (top of playlist)
        playlist.add(0, "Devil In I");
        System.out.println("\nAfter inserting 'Devil In I' at the top:");
        printList(playlist);

        // 4. Remove a song from the middle (remove index 2, for example)
        String removed = playlist.remove(2);
        System.out.println("\nRemoved from middle: " + removed);
        System.out.println("After removal:");
        printList(playlist);
    }

    // LL2 – To-Do List with Priorities
    private static void runLL2_TodoList() {

        CSLinkedList<String> todo = new CSLinkedList<>();

        System.out.println("=== To-Do List with Priorities (LL2) ===");

        // 1. Add regular tasks (end of list)
        todo.add("Buy groceries");
        todo.add("Finish homework");
        todo.add("Play Games");

        System.out.println("\nAfter adding regular tasks:");
        printList(todo);

        // 2. Add urgent tasks at the front (index 0)
        todo.add(0, "Pay bills (URGENT)");
        todo.add(0, "Fix leaking sink (URGENT)");

        System.out.println("\nAfter adding urgent tasks at the front:");
        printList(todo);

        // 3. Remove completed task by index
        int removeIndex = 2; // example
        String removed = todo.remove(removeIndex);

        System.out.println("\nCompleted and removed: " + removed);
        System.out.println("After removal:");
        printList(todo);
    }

    // LL3 – Course Waitlist (No Duplicates)
    private static void runLL3_CourseWaitlist() {
        // TODO: Implement task LL3 here.
        // You may add a helper method addIfAbsent(E item) to CSLinkedList if needed.
        CSLinkedList<String> waitlist = new CSLinkedList<>();

        System.out.println("=== Course Waitlist (No Duplicates) ===");

        waitlist.addIfAbsent("Alice");
        waitlist.addIfAbsent("Bob");
        waitlist.addIfAbsent("Charlie");
        waitlist.addIfAbsent("Alice");   // duplicate
        waitlist.addIfAbsent("Bob");     // duplicate
        waitlist.addIfAbsent("Diana");

        System.out.println("Final waitlist:");
        printList(waitlist);
    }

    // LL4 – Text Editor Line Manager
    private static void runLL4_TextEditorLines() {
        // TODO: Implement task LL4 here.
        CSLinkedList<String> lines = new CSLinkedList<>();

        lines.add("int x = 0;");
        lines.add("x++;");
        lines.add("System.out.println(x);");

        System.out.println("Original lines:");
        printList(lines);

        // Insert a new line in the middle (like pressing Enter)
        lines.add(1, "if (x > 0) {");
        lines.add(3, "}"); // after "x++;" line

        System.out.println("\nAfter inserting lines:");
        printList(lines);

        // Delete a line (like backspace/delete), e.g., remove line 2
        String removed = lines.remove(2);
        System.out.println("\nDeleted line: " + removed);
        System.out.println("After deletion:");
        printList(lines);
    }

    // LL5 – Recently Contacted Friends (Move to Front)
    private static void runLL5_RecentlyContacted() {
        // TODO: Implement task LL5 here.
        // You may add a helper method moveToFront(E item) to CSLinkedList if needed.
        CSLinkedList<String> friends = new CSLinkedList<>();

        friends.add("Matt");
        friends.add("Jake");
        friends.add("Candy");
        friends.add("Maya");

        System.out.println("Initial recently-contacted list:");
        printList(friends);

        System.out.println("\nMessage Matt (move to front):");
        friends.moveToFront("Matt");
        printList(friends);

        System.out.println("\nMessage Candy (move to front):");
        friends.moveToFront("Candy");
        printList(friends);

        System.out.println("\nMessage Maya (move to front):");
        friends.moveToFront("Maya");
        printList(friends);
    }

    // LL6 – Shopping List: Insert After Item
    private static void runLL6_ShoppingListAddAfter() {
        // TODO: Implement task LL6 here.
        // You may add a helper method addAfter(E target, E newItem) to CSLinkedList if needed.
        CSLinkedList<String> shopping = new CSLinkedList<>();

        shopping.add("Coffee");
        shopping.add("Bread");
        shopping.add("Milk");

        System.out.println("Original shopping list:");
        printList(shopping);

        System.out.println("\nInsert 'Sugar' after 'Coffee':");
        shopping.addAfter("Coffee", "Sugar");
        printList(shopping);

        System.out.println("\nInsert 'Jam' after 'Bread':");
        shopping.addAfter("Bread", "Jam");
        printList(shopping);
    }

    // LL7 – Bus Route Stops
    private static void runLL7_BusRouteStops() {
        // TODO: Implement task LL7 here.
        CSLinkedList<String> stops = new CSLinkedList<>();

        stops.add("Stop A");
        stops.add("Stop B");
        stops.add("Stop C");
        stops.add("Stop D");

        System.out.println("Original route:");
        printList(stops);

        System.out.println("\nAdd new stop 'Stop B2' between B and C:");
        stops.add(2, "Stop B2");
        printList(stops);

        System.out.println("\nRemove closed stop 'Stop C':");
        int idx = stops.indexOf("Stop C");
        if (idx != -1) {
            stops.remove(idx);
        }
        printList(stops);
    }

    // LL8 – Event Schedule (Insert by Time)
    private static void runLL8_EventScheduleSorted() {
        // TODO: Implement task LL8 here.
        // You may add a helper method addInOrder(E item, Comparator<E> cmp) to CSLinkedList if needed.
        CSLinkedList<String> events = new CSLinkedList<>();

        Comparator<String> byTime = (a, b) -> a.substring(0, 5).compareTo(b.substring(0, 5));

        events.addInOrder("09:00 Breakfast", byTime);
        events.addInOrder("13:30 Lunch", byTime);
        events.addInOrder("08:00 Workout", byTime);
        events.addInOrder("18:00 Dinner", byTime);
        events.addInOrder("12:00 Meeting", byTime);

        System.out.println("Scheduled events (sorted by time):");
        printList(events);
    }

    // LL9 – Bug Tracker List (Remove by ID)
    private static void runLL9_BugTrackerRemoveById() {
        // TODO: Implement task LL9 here.
        // You may add a helper method removeFirstOccurrence(E item) to CSLinkedList if needed.
        CSLinkedList<Integer> bugs = new CSLinkedList<>();

        bugs.add(101);
        bugs.add(202);
        bugs.add(303);
        bugs.add(202);
        bugs.add(404);

        System.out.println("Original bug list:");
        printList(bugs);

        System.out.println("\nRemove first occurrence of bug 202:");
        bugs.removeFirstOccurrence(202);
        printList(bugs);
    }

    // LL10 – Playlist Shuffle Copy
    private static void runLL10_PlaylistShuffleCopy() {
        // TODO: Implement task LL10 here.
        // You may add a helper method copy() to CSLinkedList if needed.
        CSLinkedList<String> original = new CSLinkedList<>();
        original.add("Cliche");
        original.add("Devil In I");
        original.add("Poster Boy");
        original.add("Sienna");

        System.out.println("Original playlist:");
        printList(original);

        CSLinkedList<String> copy = original.copy();

        // "Shuffle" copy a bit by swapping two elements
        String temp = copy.get(0);
        copy.set(0, copy.get(2));
        copy.set(2, temp);

        System.out.println("\nShuffled copy:");
        printList(copy);

        System.out.println("\nOriginal should remain unchanged:");
        printList(original);
    }
}
