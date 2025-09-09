package assetmgmt;

import java.time.LocalDate;

public class Assignment {
    private int assignmentId;
    private Asset asset;
    private Employee employee;
    private LocalDate startDate;
    private LocalDate endDate;
    private String condition;

    public Assignment(int assignmentId, Asset asset, Employee employee, LocalDate startDate) {
        this.assignmentId = assignmentId;
        this.asset = asset;
        this.employee = employee;
        this.startDate = startDate;
        this.condition = "Good";
    }

    public int getAssignmentId() { return assignmentId; }
    public Asset getAsset() { return asset; }
    public Employee getEmployee() { return employee; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getCondition() { return condition; }

    public void setCondition(String condition) { this.condition = condition; }

    public void close(LocalDate endDate, String condition) {
        this.endDate = endDate;
        this.condition = condition;
    }

    public void printSummary() {
        System.out.println("Assignment #" + assignmentId + " | Asset: " + asset.getModel() +
                           " | Employee: " + employee.getName() +
                           " | Start: " + startDate +
                           " | End: " + (endDate == null ? "Active" : endDate));
    }
}
