package collection;

import java.util.LinkedList;

public class LinkList1 {

    public static void main(String[] args) {
        LinkedList<String> Names = new LinkedList<String>();

        Names.add(null);
        Names.add("Harish");
        Names.add("Vidya");
        Names.add("Om");
        Names.add("deep");
        Names.add("Bhairav");
        Names.add("Sahil");
        Names.add("Himanshu");

        System.out.println("After adding values:");
        System.out.println(Names);

        // Add using index
        Names.add(0, "zade");

        // Other List methods
        Names.clone();
        Names.contains("A");
        Names.get(1);
        Names.indexOf("C");
        Names.isEmpty();
        Names.remove(2);
        Names.set(1, null);
        Names.size();

        // ---------------------------
        // LINKEDLIST ONLY METHODS
        // ---------------------------

        Names.offer("Ramesh");        // Add at end
        Names.offerFirst("First");    // Add at start
        Names.offerLast("Last");      // Add at end

        System.out.println("After offer methods:");
        System.out.println(Names);

        System.out.println("peek(): " + Names.peek());           // First value
        System.out.println("peekFirst(): " + Names.peekFirst()); // First value
        System.out.println("peekLast(): " + Names.peekLast());   // Last value

        System.out.println("poll(): " + Names.poll());           // Remove first
        System.out.println("pollFirst(): " + Names.pollFirst()); // Remove first
        System.out.println("pollLast(): " + Names.pollLast());   // Remove last

        System.out.println("Final LinkedList:");
        System.out.println(Names);
    }
}
