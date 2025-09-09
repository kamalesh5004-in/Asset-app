package assetmgmt;

public class Employee {
    private int empId;
    private String name;
    private String email;
    private String department;

    public Employee(int empId, String name, String email, String department) {
        this.empId = empId;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }

    public void updateEmail(String email) { this.email = email; }
    public void changeDepartment(String department) { this.department = department; }

    public String info() {
        return empId + ": " + name + " (" + department + ")";
    }
}
