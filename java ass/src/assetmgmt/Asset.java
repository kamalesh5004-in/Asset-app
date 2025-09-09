package assetmgmt;

public abstract class Asset {
    private int assetId;
    private String type;        // Laptop / Phone / Monitor
    private String model;
    private String status;      // IN_STOCK, ASSIGNED, RETIRED
    private Employee assignedTo;

    public Asset(int assetId, String type, String model) {
        this.assetId = assetId;
        this.type = type;
        this.model = model;
        this.status = "IN_STOCK";
        this.assignedTo = null;
    }

    // Encapsulation: getters & setters
    public int getAssetId() { return assetId; }
    public String getType() { return type; }
    public String getModel() { return model; }
    public String getStatus() { return status; }
    public Employee getAssignedTo() { return assignedTo; }

    protected void setStatus(String status) { this.status = status; }
    protected void setAssignedTo(Employee e) { this.assignedTo = e; }

    // Business methods
    public void assignTo(Employee e) {
        if ("IN_STOCK".equals(status)) {
            setStatus("ASSIGNED");
            setAssignedTo(e);
            System.out.println(type + " [" + model + "] assigned to " + e.getName());
        } else {
            System.out.println("Asset not available for assignment.");
        }
    }

    public void returnAsset() {
        if ("ASSIGNED".equals(status)) {
            System.out.println(type + " [" + model + "] returned by " + assignedTo.getName());
            setAssignedTo(null);
            setStatus("IN_STOCK");
        }
    }

    public void retire() {
        setStatus("RETIRED");
        System.out.println(type + " [" + model + "] has been retired.");
    }

    // Overridden by subclasses
    public abstract double depreciation();
    public abstract void display();
}
