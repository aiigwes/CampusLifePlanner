package campuslife;

import java.util.ArrayList;
import java.util.List;

public class CampusLifePlanner2 {
    public static void main(String[] args) {
        // Create courses
        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Discrete Math", "Prof. Kim", 3);
        Course english = new Course("English", "Ms. Brown", 3);

        List<Course> courses = List.of(oop, math, english);

        // Create plan items collection
        List<PlanItem> planItems = new ArrayList<>();

        // Add Assignments
        planItems.add(new Assignment("Lab 2", oop, 3, 1));
        planItems.add(new Assignment("Homework", math, 2, 0));
        planItems.add(new Assignment("Essay", english, 4, 5));

        // Add Exam Preparations
        planItems.add(new ExamPreparation("Final Review", oop, "Final", 7, 300, 10));
        planItems.add(new ExamPreparation("Midterm Prep", math, "Midterm", 3, 240, 8));
        planItems.add(new ExamPreparation("Vocabulary Quiz", english, "Quiz", 1, 45, 6));

        // Add Club Events
        planItems.add(new ClubEvent("Hackathon", "CS Club", "Lab 101", 4, 180, true));
        planItems.add(new ClubEvent("Study Group", "Math Club", "Library", 2, 120, false));
        planItems.add(new ClubEvent("Guest Lecture", "English Society", "Hall A", 0, 90, true));

        // Create study sessions
        List<StudySession> sessions = List.of(
                new StudySession(oop, 90),
                new StudySession(math, 60),
                new StudySession(oop, 30),
                new StudySession(english, 120),
                new StudySession(math, 45)
        );

        // Print all courses
        System.out.println("\n                COURSES");

        for (Course c : courses) {
            System.out.println("  * " + c);
        }

        // Print all plan items (polymorphism in action)
        System.out.println("\n         ALL ACTIVITIES (Plan Items)");
        for (PlanItem item : planItems) {
            System.out.println("  " + item);
        }

        // Calculate statistics
        System.out.println("\n              STATISTICS");


        double totalHours = 0;
        int incompleteCount = 0;
        for (PlanItem item : planItems) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
                incompleteCount++;
            }
        }
        System.out.printf("  Incomplete items: %d%n", incompleteCount);
        System.out.printf("  Total hours remaining: %.1f%n", totalHours);

        // Count by type
        long assignments = planItems.stream().filter(i -> i instanceof Assignment).count();
        long exams = planItems.stream().filter(i -> i instanceof ExamPreparation).count();
        long events = planItems.stream().filter(i -> i instanceof ClubEvent).count();

        System.out.println("\n  By type:");
        System.out.printf("    - Assignments: %d%n", assignments);
        System.out.printf("    - Exam Prep: %d%n", exams);
        System.out.printf("    - Club Events: %d%n", events);

        // Study time per course
        System.out.println("\n         STUDY TIME PER COURSE");
        for (Course c : courses) {
            double hours = 0;
            for (StudySession s : sessions) {
                if (s.getCourse() == c) {
                    hours += s.hours();
                }
            }
            System.out.printf("  %s: %.1f hours%n", c.getName(), hours);
        }

        // Mark an assignment as completed
        System.out.println("\n      AFTER COMPLETING AN ASSIGNMENT");

        for (PlanItem item : planItems) {
            if (item instanceof Assignment && item.getTitle().equals("Lab 2")) {
                System.out.println("  Before: " + item);
                item.markCompleted();
                System.out.println("  After: " + item);
                break;
            }
        }

        // Recalculate remaining hours
        double newTotalHours = 0;
        for (PlanItem item : planItems) {
            if (!item.isCompleted()) {
                newTotalHours += item.getEstimatedHours();
            }
        }
        System.out.printf("%n  New remaining hours: %.1f hours ", newTotalHours);
        System.out.printf("(reduced by %.1f hours)%n", totalHours - newTotalHours);

        // Show urgent items
        System.out.println("\n         CURRENT URGENT ITEMS");
        boolean hasUrgent = false;
        for (PlanItem item : planItems) {
            if (item.isUrgent()) {
                System.out.println(" !!! " + item.getTitle() + " (" + item.getItemType() + ")");
                hasUrgent = true;
            }
        }
        if (!hasUrgent) {
            System.out.println("  No urgent items!");
        }
    }
}
