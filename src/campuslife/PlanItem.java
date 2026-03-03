package campuslife;

public abstract class PlanItem {
    protected String title;
    protected int daysUntil;
    protected int estimatedMinutes;
    protected boolean completed;

    public PlanItem(String title, int daysUntil, int estimatedMinutes) {
        this.title = title;
        this.daysUntil = daysUntil;
        this.estimatedMinutes = estimatedMinutes;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysUntil() {
        return daysUntil;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public double getEstimatedHours() {
        return estimatedMinutes / 60.0;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public abstract boolean isUrgent();

    public abstract String getItemType();

    public abstract String getDetails();

    @Override
    public String toString() {
        String status = completed ? "[✓]" : "[ ]";
        String urgent = isUrgent() ? "URGENT" : "";
        return String.format("%s %s: %s (in %d days, %.1f hrs)%s - %s",
                status, getItemType(), title, daysUntil, getEstimatedHours(), urgent, getDetails());
    }
}
