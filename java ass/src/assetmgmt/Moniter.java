package assetmgmt;

public class Moniter extends Asset {
    private int sizeInInches;
    private String resolution;
    private int purchaseYear;

    public Moniter(int id, String model, int sizeInInches, String resolution, int purchaseYear) {
        super(id, "Monitor", model);
        this.sizeInInches = sizeInInches;
        this.resolution = resolution;
        this.purchaseYear = purchaseYear;
    }

    @Override
    public double depreciation() {
        int age = 2025 - purchaseYear;
        return Math.max(0, 100 - (age * 10));
    }

    @Override
    public void display() {
        System.out.println("Monitor: " + getModel() + " | " 
                           + sizeInInches + " inch " + resolution
                           + " | Status: " + getStatus());
    }
}
