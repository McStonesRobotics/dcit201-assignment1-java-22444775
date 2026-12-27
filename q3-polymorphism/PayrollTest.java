// Name: Noble Ekpe Thompson
// Student ID: 22444775
// Question 3: polymorphism

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Scott McCall", "STAFF001", 4000.00),

            new HourlyEmployee("Troy Dax", "STAFF002", 20.00, 170),

            new CommissionEmployee("Tom Mcdonald", "STAFF003", 2000.00, 10000.00, 0.05),

            new Intern("Ben Tennyson", "STAFF004")
        };

        System.out.println("STAFF PAYROLL SYSTEM");
        System.out.println("----------------------------------------");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println("Description: " + Payroll.describe(employee));
            System.out.println("----------------------------------------");
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("----------------------------------------");

        Employee selectedEmployee = staff[2];

        System.out.printf("10%% Bonus: GHS %.2f%n", Payroll.calculateBonus(selectedEmployee));

        System.out.printf("15%% Bonus: GHS %.2f%n", Payroll.calculateBonus(selectedEmployee, 15.0));
    }
}
