// ListStackDriver.java
// Starter file for the Stack portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runS4_ReverseWord).

public class ListStackDriver {

    public static void main(String[] args) {
        // Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runS1_BrowserBackButton();
        //runS2_TextEditorUndo();
        //runS3_BalancedParentheses();
        //runS4_ReverseWord();
        //runS5_DirectoryNavigation();
        //runS6_CalculatorHistory();
        //runS7_PalindromeChecker();
        //runS8_FunctionCallStack();
        //runS9_StackOfPlates();
    }

    // Helper: print stack from top to bottom without destroying it
    private static <E> void printStackTopDown(ListStack<E> stack) {
        ListStack<E> temp = new ListStack<>();
        java.util.ArrayList<E> buffer = new java.util.ArrayList<>();

        // Pop all into temp, recording as we go
        while (!stack.isEmpty()) {
            E e = stack.pop();
            buffer.add(e);   // top to bottom
            temp.push(e);
        }

        // Restore original stack
        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }

        System.out.println("[top -> bottom]");
        for (E e : buffer) {
            System.out.println("  " + e);
        }
    }

    // S1 – Browser Back Button
    private static void runS1_BrowserBackButton() {
        System.out.println("=== S1 – Browser Back Button ===");

        ListStack<String> pages = new ListStack<>();

        // Visiting pages
        pages.push("home.html");
        pages.push("about.html");
        pages.push("products.html");
        pages.push("contact.html");

        System.out.println("Visited pages (stack):");
        printStackTopDown(pages);
        System.out.println("Current page: " + pages.peek());

        // Press Back
        System.out.println("\n[Back]");
        pages.pop();
        System.out.println("Current page after Back: " + pages.peek());
        System.out.println("History now:");
        printStackTopDown(pages);

        System.out.println("\n[Back]");
        pages.pop();
        System.out.println("Current page after Back: " + pages.peek());
        System.out.println("History now:");
        printStackTopDown(pages);
    }

    // S2 – Undo in a Text Editor
    private static void runS2_TextEditorUndo() {
        System.out.println("=== S2 – Text Editor Undo ===");

        ListStack<String> history = new ListStack<>();
        String document = "";

        // Start with empty doc
        history.push(document);
        System.out.println("Initial document: \"" + document + "\"");

        // Type "Hello"
        document = "Hello";
        history.push(document);
        System.out.println("After typing: \"" + document + "\"");

        // Add ", world"
        document = "Hello, world";
        history.push(document);
        System.out.println("After typing: \"" + document + "\"");

        // Add "!!!"
        document = "Hello, world!!!";
        history.push(document);
        System.out.println("After typing: \"" + document + "\"");

        // Undo once
        System.out.println("\nUndo 1:");
        history.pop();                   // remove current
        document = history.peek();       // previous state
        System.out.println("Document is now: \"" + document + "\"");

        // Undo again
        System.out.println("\nUndo 2:");
        history.pop();
        document = history.peek();
        System.out.println("Document is now: \"" + document + "\"");
    }

    // S3 – Checking Balanced Parentheses
    private static void runS3_BalancedParentheses() {
        System.out.println("=== S3 – Balanced Parentheses ===");

        String[] tests = {
                "()", "(())", "(()())", "(()", "())(", "((()))())", ""
        };

        for (String expr : tests) {
            boolean balanced = isBalanced(expr);
            System.out.println("\"" + expr + "\" -> " + (balanced ? "Balanced" : "Not balanced"));
        }
    }

    private static boolean isBalanced(String expr) {
        ListStack<Character> stack = new ListStack<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }

        return stack.isEmpty();
    }

    // S4 – Reversing a Word Using a Stack
    private static void runS4_ReverseWord() {
        System.out.println("=== S4 – Reverse Word ===");

        String word = "stack";
        System.out.println("Original word: " + word);

        ListStack<Character> stack = new ListStack<>();

        // Push each char
        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        // Pop to build reversed
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println("Reversed word: " + reversed);
    }

    // S5 – Directory Navigation (cd / cd ..)
    private static void runS5_DirectoryNavigation() {
        System.out.println("=== S5 – Directory Navigation ===");

        ListStack<String> dirs = new ListStack<>();

        // Simulate commands
        cd(dirs, "home");
        cd(dirs, "user");
        cd(dirs, "documents");
        printPath(dirs);

        System.out.println("\ncd ..");
        cdUp(dirs);
        printPath(dirs);

        System.out.println("\ncd projects");
        cd(dirs, "projects");
        printPath(dirs);

        System.out.println("\ncd ..");
        cdUp(dirs);
        printPath(dirs);
    }

    private static void cd(ListStack<String> dirs, String folder) {
        dirs.push(folder);
        System.out.println("cd " + folder);
    }

    private static void cdUp(ListStack<String> dirs) {
        if (!dirs.isEmpty()) {
            String popped = dirs.pop();
            System.out.println("cd .. (leaving " + popped + ")");
        } else {
            System.out.println("Already at root, cannot cd ..");
        }
    }

    private static void printPath(ListStack<String> dirs) {
        // We want something like /home/user/documents
        ListStack<String> temp = new ListStack<>();
        java.util.ArrayList<String> buffer = new java.util.ArrayList<>();

        while (!dirs.isEmpty()) {
            String d = dirs.pop();
            buffer.add(d);
            temp.push(d);
        }
        while (!temp.isEmpty()) {
            dirs.push(temp.pop());
        }

        StringBuilder path = new StringBuilder("/");
        for (int i = buffer.size() - 1; i >= 0; i--) {
            path.append(buffer.get(i));
            if (i != 0) path.append("/");
        }
        System.out.println("Current path: " + path);
    }

    // S6 – History of Calculator Operations
    private static void runS6_CalculatorHistory() {
        System.out.println("=== S6 – Calculator History ===");

        ListStack<String> history = new ListStack<>();

        // Perform some "operations"
        history.push("5 + 3 = 8");
        history.push("8 * 2 = 16");
        history.push("16 - 4 = 12");

        System.out.println("History:");
        printStackTopDown(history);

        System.out.println("\nUndo last operation:");
        String undone = history.pop();
        System.out.println("Undid: " + undone);

        System.out.println("History now:");
        printStackTopDown(history);
    }

    // S7 – Palindrome Checker
    private static void runS7_PalindromeChecker() {
        System.out.println("=== S7 – Palindrome Checker ===");

        String[] tests = {"racecar", "level", "hello", "noon", "abba", "abc"};

        for (String word : tests) {
            boolean isPal = isPalindrome(word);
            System.out.println(word + " -> " + (isPal ? "Palindrome" : "Not a palindrome"));
        }
    }

    private static boolean isPalindrome(String word) {
        ListStack<Character> stack = new ListStack<>();

        // Push all chars
        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        // Build reversed by popping
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return word.equals(reversed.toString());
    }

    // S8 – Function Call Stack Simulator
    private static void runS8_FunctionCallStack() {
        System.out.println("=== S8 – Function Call Stack ===");

        ListStack<String> calls = new ListStack<>();

        callFunction(calls, "main");
        callFunction(calls, "funcA");
        callFunction(calls, "funcB");
        callFunction(calls, "funcC");

        System.out.println("\nCurrent call stack:");
        printStackTopDown(calls);

        System.out.println("\nReturning from funcC:");
        returnFunction(calls);

        System.out.println("Returning from funcB:");
        returnFunction(calls);

        System.out.println("Current call stack:");
        printStackTopDown(calls);

        System.out.println("\nReturning from funcA:");
        returnFunction(calls);

        System.out.println("Returning from main:");
        returnFunction(calls);

        if (calls.isEmpty()) {
            System.out.println("Call stack is now empty.");
        }
    }

    private static void callFunction(ListStack<String> calls, String name) {
        calls.push(name);
        System.out.println("call " + name);
    }

    private static void returnFunction(ListStack<String> calls) {
        if (!calls.isEmpty()) {
            String fn = calls.pop();
            System.out.println("return from " + fn);
        } else {
            System.out.println("No function to return from.");
        }
    }

    // S9 – Stack of Plates (Capacity-Limited Stack)
    private static void runS9_StackOfPlates() {
        System.out.println("=== S9 – Stack of Plates (Capacity-Limited) ===");

        int capacity = 3;
        ListStack<String> plates = new ListStack<>();

        pushWithCapacity(plates, "Plate 1", capacity);
        pushWithCapacity(plates, "Plate 2", capacity);
        pushWithCapacity(plates, "Plate 3", capacity);
        pushWithCapacity(plates, "Plate 4", capacity); // should be rejected

        System.out.println("\nCurrent stack of plates:");
        printStackTopDown(plates);

        System.out.println("\nRemoving a plate...");
        plates.pop();

        System.out.println("Now trying to add another plate:");
        pushWithCapacity(plates, "Plate 4", capacity);

        System.out.println("\nFinal stack of plates:");
        printStackTopDown(plates);
    }

    private static void pushWithCapacity(ListStack<String> stack, String item, int capacity) {
        if (stack.size() >= capacity) {
            System.out.println("Cannot push \"" + item + "\" – stack is at capacity (" + capacity + ")");
        } else {
            stack.push(item);
            System.out.println("Pushed: " + item);
        }
    }
}
