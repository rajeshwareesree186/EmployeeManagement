import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public boolean addEmployee(Employee e) throws SQLException {

        String sql = "insert into employees values (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getDepartment());
            ps.setBigDecimal(5, e.getSalary());

            return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> viewAllEmployees() throws SQLException {

        List<Employee> list = new ArrayList<>();

        String sql = "select * from employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Employee e = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("email"),
                    rs.getString("department"),
                    rs.getBigDecimal("salary")
                );

                list.add(e);
            }
        }

        return list;
    }

    public Employee searchEmployee(int id) throws SQLException {

        String sql = "select * from employees where employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getBigDecimal("salary")
                    );
                }
            }
        }

        return null;
    }

    public boolean updateEmployee(Employee e) throws SQLException {

        String sql = "update employees set employee_name = ?, email = ?, department = ? where employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getEmployeeName());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getDepartment());
            ps.setInt(4, e.getEmployeeId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSalary(int id, BigDecimal salary) throws SQLException {

        String sql = "update employees set salary = ? where employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {

        String sql = "delete from employees where employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> getEmployeesByDepartment(String department) throws SQLException {

        List<Employee> list = new ArrayList<>();

        String sql = "select * from employees where department = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Employee e = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getBigDecimal("salary")
                    );

                    list.add(e);
                }
            }
        }

        return list;
    }

    public Employee getHighestPaidEmployee() throws SQLException {

        String sql = "select * from employees order by salary desc limit 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                return new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("employee_name"),
                    rs.getString("email"),
                    rs.getString("department"),
                    rs.getBigDecimal("salary")
                );
            }
        }

        return null;
    }

    public BigDecimal getAverageSalary() throws SQLException {

        String sql = "select avg(salary) from employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        }

        return BigDecimal.ZERO;
    }
}