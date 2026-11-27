/**
 * Full-time employee: fixed monthly salary plus a monthly bonus.
 * Monthly Salary = monthlySalary (basic) + monthlyBonus
 */
public class FullTimeEmployee extends Employee {

    private double monthlySalary;
    private double monthlyBonus;

    public FullTimeEmployee(String id, String name, Department department, int age,
                            String position, double monthlySalary, double monthlyBonus) {
        super(id, name, department, age, position);
        setMonthlySalary(monthlySalary);
        setMonthlyBonus(monthlyBonus);
    }

    public double getMonthlySalary() { return monthlySalary; }
    public double getMonthlyBonus() { return monthlyBonus; }

    public void setMonthlySalary(double monthlySalary) {
        if (monthlySalary < 0)
            throw new IllegalArgumentException("Salary cannot be negative.");
        this.monthlySalary = monthlySalary;
    }

    public void setMonthlyBonus(double monthlyBonus) {
        if (monthlyBonus < 0)
            throw new IllegalArgumentException("Bonus cannot be negative.");
        this.monthlyBonus = monthlyBonus;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary + monthlyBonus;
    }

    @Override
    public String getType() {
        return "Full-Time";
    }
}
