package library;

import java.util.*;

public class Admin extends Librarian {
    private List<Branch> branches = new ArrayList<>();

    public Admin(String name) { super(name); }

    public void addBranch(Branch branch) {
        branches.add(branch);
        System.out.println("Branch added: " + branch.getName());
    }

    public void removeBranch(Branch branch) {
        branches.remove(branch);
        System.out.println("Branch removed: " + branch.getName());
    }

    public void viewAnalytics(List<Booking> bookings) {
        System.out.println("Analytics:");
        Map<String, Integer> count = new HashMap<>();
        for (Booking b : bookings) {
            String title = b.getBook().getTitle();
            count.put(title, count.getOrDefault(title,0)+1);
        }
        count.forEach((k,v) -> System.out.println(k + ": " + v + " bookings"));
    }
}