import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private final String name;
    private Employee head;
    private final List<Employee> employees = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Employee getHead() {
        return head;
    }

    public void setHead(Employee head) {
        this.head = head;
        if (head != null && !employees.contains(head)) {
            addEmployee(head);
        }
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    void removeEmployee(Employee employee) {
        employees.remove(employee);
    }

    @Override
    public String toString() {
        String headName = head == null ? "не назначен" : head.getName();
        return "Отдел " + name + ", начальник: " + headName;
    }
}