public class Main {
    public static void main(String[] args) {

        Employee emp1 = new IndividualEmployee("Іван", "Розробник");
        Employee emp2 = new Manager("Олена");
        Employee emp3 = new HR("Марія");

        Department devDept = new Department("Розробка", "Відділ");
        Department hrDept = new Department("HR Відділ", "Відділ");
        Department company = new Department("Компанія", "Організація");

        devDept.add(emp1);
        devDept.add(emp2);

        hrDept.add(emp3);

        company.add(devDept);
        company.add(hrDept);

        System.out.println("📋 Структура:");
        company.showDetails();

        System.out.println("\n👥 Кількість співробітників: " + company.getEmployeeCount());

        System.out.println("\n🔍 Пошук:");
        Employee found = company.findByName("Марія");

        if (found != null) {
            found.showDetails();
        } else {
            System.out.println("Не знайдено");
        }
    }
}