package campuslife;

public class ClubEvent extends PlanItem {
    private String clubName;
    private String location;
    private boolean isMandatory;

    public ClubEvent(String title, String clubName, String location,
                     int daysUntil, int estimatedMinutes, boolean isMandatory) {
        super(title, daysUntil, estimatedMinutes);
        this.clubName = clubName;
        this.location = location;
        this.isMandatory = isMandatory;
    }

    public String getClubName() {
        return clubName;
    }

    public String getLocation() {
        return location;
    }

    public boolean isMandatory() {
        return isMandatory;
    }

    @Override
    public boolean isUrgent() {
        if (completed) return false;

        if (daysUntil <= 1) return true;
        return isMandatory && daysUntil <= 3;
    }

    @Override
    public String getItemType() {
        return "CLUB EVENT";
    }

    @Override
    public String getDetails() {
        String mandatory = isMandatory ? "Mandatory" : "Optional";
        return String.format("%s at %s, %s", clubName, location, mandatory);
    }

    @Override
    public String toString() {
        String status = completed ? "[yes]" : "[no]";
        String urgent = isUrgent() ? " URGENT" : "";
        String mandatory = isMandatory ? "[MANDATORY]" : "[optional]";
        return String.format("%s CLUB EVENT: %s (in %d days, %.1f hrs)%s %s [Club: %s, Location: %s]",
                status, title, daysUntil, getEstimatedHours(), urgent, mandatory,
                clubName, location);
    }
}