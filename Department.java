import java.util.*;

class Department implements Employee {
    private String name;
    private String position;
    private List<Employee> subordinates = new ArrayList<>();

    public Department(String name, String position) {
        this.name = name;
        this.position = position;
    }

    @Override
    public void add(Employee e) {
        if (!subordinates.contains(e)) {
            subordinates.add(e);
        } else {
            System.out.println("⚠ Вже існує в цьому відділі");
        }
    }

    @Override
    public void remove(Employee e) {
        subordinates.remove(e);
    }

    @Override
    public List<Employee> getSubordinates() {
        return subordinates;
    }

    @Override
    public void showDetails() {
        System.out.println(position + ": " + name);

        for (Employee e : subordinates) {
            e.showDetails();
        }
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;

        for (Employee e : subordinates) {
            count += e.getEmployeeCount();
        }

        return count;
    }

    @Override
    public Employee findByName(String searchName) {
        for (Employee e : subordinates) {
            Employee found = e.findByName(searchName);
            if (found != null) return found;
        }
        return null;
    }
}