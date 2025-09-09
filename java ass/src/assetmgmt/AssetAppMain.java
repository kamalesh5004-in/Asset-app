 package assetmgmt;

public class AssetAppMain {
    public static void main(String[] args) {
        AssetService service = new AssetService();

        // Employees
        Employee e1 = new Employee(1, "Kamalesh", "kamalesh@company.com", "IT");
        Employee e2 = new Employee(2, "Arun", "arun@company.com", "HR");
        service.registerEmployee(e1);
        service.registerEmployee(e2);

        // Assets
        Asset l1 = new Laptop(101, "Dell XPS", "i7", 16, 512, 2023);
        Asset p1 = new Phone(102, "iPhone 14", "iOS", 128, 2024);
        Asset m1 = new Moniter(103, "LG UltraWide", 34, "4K", 2022);

        service.registerAsset(l1);
        service.registerAsset(p1);
        service.registerAsset(m1);

        // Assign assets (overloaded methods)
        service.assignAsset(101, 1);
        service.assignAsset(p1, e2);

        // Return and retire
        service.returnAsset(101);
        service.retireAsset(103);

        // Reports
        service.auditReport();
        service.departmentWiseReport();
    }
}
