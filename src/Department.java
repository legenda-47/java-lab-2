public class Department {
    private final String name;
    private Employee head;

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
    }

    @Override
    public String toString() {
        String headName = head == null ? "не назначен" : head.getName();
        return "Отдел " + name + ", начальник: " + headName;
    }
}