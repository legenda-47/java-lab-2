public class Employee {
    private final String name;
    private Department department;

    public Employee(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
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