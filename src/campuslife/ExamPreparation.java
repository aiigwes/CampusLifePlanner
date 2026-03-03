package campuslife;

public class ExamPreparation extends PlanItem {
    private Course course;
    private String examType;
    private int priority;

    public ExamPreparation(String title, Course course, String examType,
                           int daysUntil, int estimatedMinutes, int priority) {
        super(title, daysUntil, estimatedMinutes);
        this.course = course;
        this.examType = examType;
        this.priority = priority;
    }

    public Course getCourse() {
        return course;
    }

    public String getExamType() {
        return examType;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public boolean isUrgent() {
        if (completed) return false;

        switch (examType.toLowerCase()) {
            case "final":
                return daysUntil <= 5 || priority >= 9;
            case "midterm":
                return daysUntil <= 3 || priority >= 8;
            case "quiz":
                return daysUntil <= 1 || priority >= 7;
            default:
                return daysUntil <= 2;
        }
    }

    @Override
    public String getItemType() {
        return "EXAM PREP";
    }

    @Override
    public String getDetails() {
        return String.format("%s %s, Priority: %d/10", course.getName(), examType, priority);
    }

    @Override
    public String toString() {
        String status = completed ? "[yes]" : "[no]";
        String urgent = isUrgent() ? "URGENT" : "";
        return String.format("%s EXAM PREP: %s (in %d days, %.1f hrs)%s [Course: %s, Type: %s, Priority: %d/10]",
                status, title, daysUntil, getEstimatedHours(), urgent,
                course.getName(), examType, priority);
    }
}