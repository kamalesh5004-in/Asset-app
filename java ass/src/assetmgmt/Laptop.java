package assetmgmt;

public class Laptop extends Asset {
    private String processor;
    private int ramSize;
    private int storageSize;
    private int purchaseYear;

    public Laptop(int id, String model, String processor, int ramSize, int storageSize, int purchaseYear) {
        super(id, "Laptop", model);
        this.processor = processor;
        this.ramSize = ramSize;
        this.storageSize = storageSize;
        this.purchaseYear = purchaseYear;
    }

    @Override
    public double depreciation() {
        int age = 2025 - purchaseYear;
        return Math.max(0, 100 - (age * 20));
    }

    @Override
    public void display() {
        System.out.println("Laptop: " + getModel() + " | CPU: " + processor +
                           " | RAM: " + ramSize + "GB | Storage: " + storageSize +
                           "GB | Status: " + getStatus());
    }
}
