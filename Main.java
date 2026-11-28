import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static EmployeeService service = new EmployeeService();

    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("please enter a valid number");
            }
        }
    }

    public static BigDecimal readSalary(String message) {

        while (true) {

            System.out.print(message);

            try {
                BigDecimal salary = new BigDecimal(sc.nextLine().trim());

                if (salary.compareTo(BigDecimal.ZERO) < 0) {
                    System.out.println("salary cannot be negative");
                } else {
                    return salary;
                }

            } catch (NumberFormatException e) {
                System.out.println("please enter a valid salary");
            }
        }
    }

    public static void displayEmployee(Employee e) {

        System.out.println("employee id: " + e.getEmployeeId());
        System.out.println("name: " + e.getEmployeeName());
        System.out.println("email: " + e.getEmail());
        System.out.println("department: " + e.getDepartment());
        System.out.println("salary: " + e.getSalary());
        System.out.println("-------------------------");
    }

    public static void displayList(List<Employee> list) {

        if (list.isEmpty()) {
            System.out.println("no employees found");
        } else {
            for (Employee e : list) {
                displayEmployee(e);
            }
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            choice = readInt("Enter Your Choice: ");

            try {

                switch (choice) {

                    case 1:

                        int id = readInt("Enter employee id: ");

                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter department: ");
                        String department = sc.nextLine();

                        BigDecimal salary = readSalary("Enter salary: ");

                        Employee e = new Employee(id, name, email, department, salary);

                        if (service.addEmployee(e)) {
                            System.out.println("employee added successfully");
                        } else {
                            System.out.println("employee not added");
                        }

                        break;

                    case 2:

                        displayList(service.viewAllEmployees());

                        break;

                    case 3:

                        id = readInt("Enter employee id: ");

                        Employee found = service.searchEmployee(id);

                        if (found != null) {
                            displayEmployee(found);
                        } else {
                            System.out.println("employee not found");
                        }

                        break;

                    case 4:

                        id = readInt("Enter employee id: ");

                        found = service.searchEmployee(id);

                        if (found == null) {
                            System.out.println("employee not found");
                            break;
                        }

                        System.out.print("Enter new name: ");
                        name = sc.nextLine();

                        System.out.print("Enter new email: ");
                        email = sc.nextLine();

                        System.out.print("Enter new department: ");
                        department = sc.nextLine();

                        Employee updated = new Employee(
                            id, name, email, department, found.getSalary()
                        );

                        if (service.updateEmployee(updated)) {
                            System.out.println("employee details updated successfully");
                        } else {
                            System.out.println("update failed");
                        }

                        break;

                    case 5:

                        id = readInt("Enter employee id: ");

                        salary = readSalary("Enter new salary: ");

                        if (service.updateSalary(id, salary)) {
                            System.out.println("salary updated successfully");
                        } else {
                            System.out.println("employee not found");
                        }

                        break;

                    case 6:

                        id = readInt("Enter employee id: ");

                        if (service.deleteEmployee(id)) {
                            System.out.println("employee deleted successfully");
                        } else {
                            System.out.println("employee not found");
                        }

                        break;

                    case 7:

                        System.out.print("Enter department: ");
                        department = sc.nextLine();

                        displayList(service.getEmployeesByDepartment(department));

                        break;

                    case 8:

                        found = service.getHighestPaidEmployee();

                        if (found != null) {
                            System.out.println("highest paid employee:");
                            displayEmployee(found);
                        } else {
                            System.out.println("no employee records found");
                        }

                        break;

                    case 9:

                        BigDecimal average = service.getAverageSalary();

                        System.out.println("average salary: " + average);

                        break;

                    case 10:

                        System.out.println("thank you! program ended");

                        break;

                    default:

                        System.out.println("invalid choice");
                }

            } catch (SQLException e) {

                System.out.println("database error: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("invalid input: " + e.getMessage());
            }

        } while (choice != 10);

        sc.close();
    }
}