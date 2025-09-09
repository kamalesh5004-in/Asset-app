package assetmgmt;

import java.time.LocalDate;
import java.util.*;

public class AssetService {
    private List<Asset> assets = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    private List<Assignment> assignments = new ArrayList<>();
    private int nextAssignmentId = 1;

    // Register
    public void registerAsset(Asset a) { assets.add(a); }
    public void registerEmployee(Employee e) { employees.add(e); }

    // Overloaded assignAsset
    public void assignAsset(int assetId, int empId) {
        Asset a = findAsset(assetId);
        Employee e = findEmployee(empId);
        assignAsset(a, e, null);
    }

    public void assignAsset(Asset a, Employee e) {
        assignAsset(a, e, null);
    }

    public void assignAsset(Asset a, Employee e, LocalDate endDate) {
        if (a != null && e != null) {
            a.assignTo(e);
            Assignment assign = new Assignment(nextAssignmentId++, a, e, LocalDate.now());
            if (endDate != null) assign.close(endDate, "Good");
            assignments.add(assign);
        }
    }

    // Return asset
    public void returnAsset(int assetId) {
        Asset a = findAsset(assetId);
        if (a != null) {
            a.returnAsset();
        }
    }

    // Retire asset
    public void retireAsset(int assetId) {
        Asset a = findAsset(assetId);
        if (a != null) {
            a.retire();
        }
    }

    // Audit Report
    public void auditReport() {
        System.out.println("\n=== Audit Report ===");
        for (Asset a : assets) {
            a.display();
            System.out.println("Depreciation Value: " + a.depreciation() + "%\n");
        }
    }

    // Dept-wise report
    public void departmentWiseReport() {
        System.out.println("\n=== Department-wise Asset Count ===");
        Map<String, Integer> map = new HashMap<>();
        for (Asset a : assets) {
            if (a.getAssignedTo() != null) {
                String dept = a.getAssignedTo().getDepartment();
                map.put(dept, map.getOrDefault(dept, 0) + 1);
            }
        }
        map.forEach((k, v) -> System.out.println(k + ": " + v));
    }

    // Helpers
    private Asset findAsset(int id) {
        for (Asset a : assets) if (a.getAssetId() == id) return a;
        return null;
    }

    private Employee findEmployee(int id) {
        for (Employee e : employees) if (e.getEmpId() == id) return e;
        return null;
    }
}
