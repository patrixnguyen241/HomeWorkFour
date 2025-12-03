// ArrayQueueDriver.java
// Starter file for the Queue portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runQ2_CallCenterQueue).

public class ArrayQueueDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runQ1_PrintQueue();
        //runQ2_CallCenterQueue();
        //runQ3_ThemeParkRideLine();
        //runQ4_CustomerServiceTickets();
        //runQ5_TaskSchedulingQueue();
        //runQ6_CheckoutLine();
        //runQ7_MessageQueueChatApp();
        //runQ8_PrintSpoolingBurst();
        //runQ9_RoundRobinService();
    }
    // Small helper to print queue contents without modifying it
    private static <E> void printQueue(ArrayQueue<E> q) {
        System.out.print("[front -> ");
        boolean first = true;
        for (E item : q) {
            if (!first) System.out.print(", ");
            System.out.print(item);
            first = false;
        }
        System.out.println(" <- rear]");
    }

    // Q1 – Print Queue
    private static void runQ1_PrintQueue() {
        // TODO: Implement task Q1 here.
        System.out.println("=== Q1 – Print Queue ===");

        ArrayQueue<String> printQueue = new ArrayQueue<>();

        // Enqueue several documents
        printQueue.offer("Document1.pdf");
        printQueue.offer("Report.docx");
        printQueue.offer("Slides.pptx");
        printQueue.offer("Image.png");

        System.out.println("Initial print queue:");
        printQueue(printQueue);

        // Dequeue to "print" them
        while (printQueue.size() > 0) {
            String doc = printQueue.poll();
            System.out.println("Printing: " + doc);
            System.out.println("Queue now:");
            printQueue(printQueue);
        }
    }

    // Q2 – Call Center Queue
    private static void runQ2_CallCenterQueue() {
        // TODO: Implement task Q2 here.
        System.out.println("=== Q2 – Call Center Queue ===");

        ArrayQueue<String> callers = new ArrayQueue<>();

        // Enqueue caller names
        callers.offer("Alice");
        callers.offer("Bob");
        callers.offer("Charlie");
        callers.offer("Diana");

        System.out.println("Incoming call queue:");
        printQueue(callers);

        // Dequeue as calls are answered
        while (callers.size() > 0) {
            String caller = callers.poll();
            System.out.println("\nAnswering call from: " + caller);
            System.out.println("Remaining callers:");
            printQueue(callers);
        }
    }

    // Q3 – Theme Park Ride Line
    private static void runQ3_ThemeParkRideLine() {
        // TODO: Implement task Q3 here.
        System.out.println("=== Q3 – Theme Park Ride Line ===");

        ArrayQueue<String> riders = new ArrayQueue<>();

        // Enqueue riders
        riders.offer("Rider A");
        riders.offer("Rider B");
        riders.offer("Rider C");
        riders.offer("Rider D");
        riders.offer("Rider E");

        System.out.println("Initial ride line:");
        printQueue(riders);

        // Dequeue as they board
        while (riders.size() > 0) {
            String rider = riders.poll();
            System.out.println("\nBoarding: " + rider);
            System.out.println("Line now:");
            printQueue(riders);
        }
    }

    // Q4 – Customer Service Tickets
    private static void runQ4_CustomerServiceTickets() {
        // TODO: Implement task Q4 here.
        System.out.println("=== Q4 – Customer Service Tickets ===");

        ArrayQueue<Integer> tickets = new ArrayQueue<>();

        // Enqueue ticket IDs
        tickets.offer(1001);
        tickets.offer(1002);
        tickets.offer(1003);
        tickets.offer(1004);

        System.out.println("Ticket queue:");
        printQueue(tickets);

        // Dequeue to "handle" them
        while (tickets.size() > 0) {
            Integer ticketId = tickets.poll();
            System.out.println("\nHandling ticket #" + ticketId);
            System.out.println("Remaining tickets:");
            printQueue(tickets);
        }
    }

    // Q5 – Task Scheduling Queue
    private static void runQ5_TaskSchedulingQueue() {
        // TODO: Implement task Q5 here.
        System.out.println("=== Q5 – Task Scheduling Queue ===");

        ArrayQueue<String> tasks = new ArrayQueue<>();

        // Enqueue tasks
        tasks.offer("Load data");
        tasks.offer("Validate input");
        tasks.offer("Compute results");
        tasks.offer("Generate report");
        tasks.offer("Send email");

        System.out.println("Task queue:");
        printQueue(tasks);

        // Dequeue to "run" them
        while (tasks.size() > 0) {
            String task = tasks.poll();
            System.out.println("\nRunning task: " + task);
            System.out.println("Tasks remaining:");
            printQueue(tasks);
        }
    }

    // Q6 – Checkout Line at a Store
    private static void runQ6_CheckoutLine() {
        // TODO: Implement task Q6 here.
        System.out.println("=== Q6 – Checkout Line at a Store ===");

        ArrayQueue<String> customers = new ArrayQueue<>();

        // Enqueue customers as they arrive
        customers.offer("Customer 1");
        customers.offer("Customer 2");
        customers.offer("Customer 3");
        customers.offer("Customer 4");

        System.out.println("Checkout line:");
        printQueue(customers);

        // Dequeue as they check out
        while (customers.size() > 0) {
            String c = customers.poll();
            System.out.println("\nChecking out: " + c);
            System.out.println("Line now:");
            printQueue(customers);
        }
    }

    // Q7 – Message Queue in a Chat App
    private static void runQ7_MessageQueueChatApp() {
        // TODO: Implement task Q7 here.
        System.out.println("=== Q7 – Message Queue in a Chat App ===");

        ArrayQueue<String> messages = new ArrayQueue<>();

        // Enqueue messages in order sent
        messages.offer("Hi!");
        messages.offer("How are you?");
        messages.offer("Did you get my email?");
        messages.offer("Let's meet at 3 pm.");
        messages.offer("See you soon.");

        System.out.println("Queued messages:");
        printQueue(messages);

        // Dequeue as they are delivered
        while (messages.size() > 0) {
            String msg = messages.poll();
            System.out.println("\nDelivering message: " + msg);
            System.out.println("Messages remaining:");
            printQueue(messages);
        }
    }

    // Q8 – Print Spooling with Burst of Jobs
    private static void runQ8_PrintSpoolingBurst() {
        // TODO: Implement task Q8 here.
        System.out.println("=== Q8 – Print Spooling with Burst of Jobs ===");

        ArrayQueue<String> jobs = new ArrayQueue<>();

        // Burst of print jobs arrives
        System.out.println("Burst of jobs arriving...");
        jobs.offer("Job A");
        jobs.offer("Job B");
        jobs.offer("Job C");
        jobs.offer("Job D");
        jobs.offer("Job E");
        jobs.offer("Job F");

        System.out.println("Current job queue:");
        printQueue(jobs);

        // Dequeue to simulate printing
        while (jobs.size() > 0) {
            String job = jobs.poll();
            System.out.println("\nPrinting job: " + job);
            System.out.println("Queue now:");
            printQueue(jobs);
        }
    }

    // Q9 – Round-Robin Service (Single Queue Version)
    private static void runQ9_RoundRobinService() {
        // TODO: Implement task Q9 here.
        System.out.println("=== Q9 – Round-Robin Service ===");

        ArrayQueue<String> people = new ArrayQueue<>();

        // Enqueue people who need service
        people.offer("Alice");
        people.offer("Bob");
        people.offer("Charlie");
        people.offer("Diana");

        System.out.println("Initial queue:");
        printQueue(people);

        int totalTurns = 8; // fixed number of rounds/turns
        for (int turn = 1; turn <= totalTurns; turn++) {
            String person = people.poll();  // Dequeue person at front
            System.out.println("\nTurn " + turn + ": Serving " + person);

            // Enqueue them again – they still need service
            people.offer(person);

            System.out.println("Queue after this turn:");
            printQueue(people);
        }
    }
}
