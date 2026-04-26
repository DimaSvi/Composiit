import java.util.Collections;
import java.util.List;

class IndividualEmployee implements Employee {
    private String name;
    private String position;

    public IndividualEmployee(String name, String position) {
        this.name = name;
        this.position = position;
    }

    @Override
    public void add(Employee e) {
        throw new UnsupportedOperationException("Не можна додати підлеглих");
    }

    @Override
    public void remove(Employee e) {
        throw new UnsupportedOperationException("Немає підлеглих");
    }

    @Override
    public List<Employee> getSubordinates() {
        return Collections.emptyList();
    }

    @Override
    public void showDetails() {
        System.out.println(position + ": " + name);
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public Employee findByName(String searchName) {
        return name.equalsIgnoreCase(searchName) ? this : null;
    }
}