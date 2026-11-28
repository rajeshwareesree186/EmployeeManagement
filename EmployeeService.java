import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public boolean addEmployee(Employee e) throws SQLException {

        if (e.getEmployeeId() <= 0 || e.getEmployeeName().isBlank()
                || e.getEmail().isBlank() || e.getDepartment().isBlank()
                || e.getSalary().compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException("invalid employee details");
        }

        return dao.addEmployee(e);
    }

    public List<Employee> viewAllEmployees() throws SQLException {
        return dao.viewAllEmployees();
    }

    public Employee searchEmployee(int id) throws SQLException {
        return dao.searchEmployee(id);
    }

    public boolean updateEmployee(Employee e) throws SQLException {

        if (e.getEmployeeName().isBlank() || e.getEmail().isBlank()
                || e.getDepartment().isBlank()) {

            throw new IllegalArgumentException("details cannot be empty");
        }

        return dao.updateEmployee(e);
    }

    public boolean updateSalary(int id, BigDecimal salary) throws SQLException {

        if (salary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("salary cannot be negative");
        }

        return dao.updateSalary(id, salary);
    }

    public boolean deleteEmployee(int id) throws SQLException {
        return dao.deleteEmployee(id);
    }

    public List<Employee> getEmployeesByDepartment(String department) throws SQLException {
        return dao.getEmployeesByDepartment(department);
    }

    public Employee getHighestPaidEmployee() throws SQLException {
        return dao.getHighestPaidEmployee();
    }

    public BigDecimal getAverageSalary() throws SQLException {
        return dao.getAverageSalary();
    }
}