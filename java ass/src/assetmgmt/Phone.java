package assetmgmt;

public class Phone extends Asset {
    private String os;
    private int storage;
    private int purchaseYear;

    public Phone(int id, String model, String os, int storage, int purchaseYear) {
        super(id, "Phone", model);
        this.os = os;
        this.storage = storage;
        this.purchaseYear = purchaseYear;
    }

    @Override
    public double depreciation() {
        int age = 2025 - purchaseYear;
        return Math.max(0, 100 - (age * 25));
    }

    @Override
    public void display() {
        System.out.println("Phone: " + getModel() + " | OS: " + os +
                           " | Storage: " + storage + "GB | Status: " + getStatus());
    }
}
