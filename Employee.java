import java.util.List;

interface Employee {
    void add(Employee e);
    void remove(Employee e);
    List<Employee> getSubordinates();

    void showDetails();
    int getEmployeeCount();

    Employee findByName(String name);
}