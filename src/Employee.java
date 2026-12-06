import java.util.List;

public class Employee {
    private final String name;
    private Department department;

    public Employee(String name, Department department) {
        this.name = name;
        if (department != null) {
            this.department = department;
            department.addEmployee(this);
        }
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (this.department != null) {
            this.department.removeEmployee(this);
        }
        this.department = department;
        if (department != null) {
            department.addEmployee(this);
        }
    }

    /**
     * Задание 3: имея ссылку на сотрудника, вернуть список всех
     * сотрудников его отдела.
     */
    public List<Employee> getColleagues() {
        if (department == null) {
            return List.of();
        }
        return department.getEmployees();
    }

    @Override
    public String toString() {
        if (department == null) {
            return name + " не работает в отделе";
        }

        if (department.getHead() == this) {
            return name + " начальник отдела " + department.getName();
        }

        String headName = department.getHead() == null
                ? "не назначен"
                : department.getHead().getName();

        return name + " работает в отделе " + department.getName()
                + ", начальник которого " + headName;
    }
}