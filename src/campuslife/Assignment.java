package campuslife;

public class Assignment extends PlanItem {
    private Course course;
    private int estimatedHours;

    public Assignment(String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, daysUntilDue, estimatedHours * 60);
        this.course = course;
        this.estimatedHours = estimatedHours;
    }

    public Course getCourse() {
        return course;
    }

    public double getEstimatedHours() {
        return estimatedHours;
    }

    public int getDaysUntilDue() {
        return daysUntil;
    }

    @Override
    public boolean isUrgent() {
        return daysUntil <= 2 && !completed;
    }

    @Override
    public String getItemType() {
        return "ASSIGNMENT";
    }

    @Override
    public String getDetails() {
        return String.format("Course: %s", course.getName());
    }

    @Override
    public String toString() {
        String status = completed ? "[yes]" : "[no]";
        String urgent = isUrgent() ? " URGENT" : "";
        return String.format("%s ASSIGNMENT: %s (in %d days, %d hrs)%s [Course: %s]",
                status, title, daysUntil, estimatedHours, urgent, course.getName());
    }
}
