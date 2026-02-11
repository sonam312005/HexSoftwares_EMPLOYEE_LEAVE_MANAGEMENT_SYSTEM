import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    int leaveBalance = 20; // default leaves

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class LeaveRequest {
    int empId;
    int days;
    String status; // Pending, Approved, Rejected

    LeaveRequest(int empId, int days) {
        this.empId = empId;
        this.days = days;
        this.status = "Pending";
    }
}

public class EmployeeLeaveManagement {

    static ArrayList<Employee> employees = new ArrayList<>();
    static ArrayList<LeaveRequest> requests = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Employee Leave Management =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Apply for Leave");
            System.out.println("3. Approve/Reject Leave");
            System.out.println("4. Check Leave Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> applyLeave();
                case 3 -> manageLeave();
                case 4 -> checkBalance();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        employees.add(new Employee(id, name));
        System.out.println("Employee added successfully!");
    }

    static void applyLeave() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter number of leave days: ");
        int days = sc.nextInt();

        requests.add(new LeaveRequest(id, days));
        System.out.println("Leave request submitted (Pending).");
    }

    static void manageLeave() {
        for (LeaveRequest lr : requests) {
            if (lr.status.equals("Pending")) {
                System.out.println("\nEmployee ID: " + lr.empId + ", Days: " + lr.days);
                System.out.print("Approve (A) / Reject (R): ");
                char ch = sc.next().charAt(0);

                Employee emp = findEmployee(lr.empId);

                if (ch == 'A' || ch == 'a') {
                    if (emp != null && emp.leaveBalance >= lr.days) {
                        emp.leaveBalance -= lr.days;
                        lr.status = "Approved";
                        System.out.println("Leave Approved.");
                    } else {
                        lr.status = "Rejected";
                        System.out.println("Not enough leave balance. Rejected.");
                    }
                } else {
                    lr.status = "Rejected";
                    System.out.println("Leave Rejected.");
                }
            }
        }
    }

    static void checkBalance() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee emp = findEmployee(id);
        if (emp != null) {
            System.out.println("Leave Balance for " + emp.name + ": " + emp.leaveBalance);
        } else {
            System.out.println("Employee not found!");
        }
    }

    static Employee findEmployee(int id) {
        for (Employee e : employees) {
            if (e.id == id) {
                return e;
            }
        }
        return null;
    }
}