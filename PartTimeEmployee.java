/**
 * Part-time employee: paid by the hour.
 * Monthly Salary = Hourly Rate x Hours Worked
 */
public class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    /** Used by the existing EmployeeFileHandler (it only stores the rate): hours start at 0. */
    public PartTimeEmployee(String id, String name, Department department, int age,
                            String position, double hourlyRate) {
        this(id, name, department, age, position, hourlyRate, 0);
    }

    /** Full constructor: the lab requires the hours worked per month. */
    public PartTimeEmployee(String id, String name, Department department, int age,
                            String position, double hourlyRate, double hoursWorked) {
        super(id, name, department, age, position);
        setHourlyRate(hourlyRate);
        setHoursWorked(hoursWorked);
    }

    public double getHourlyRate() { return hourlyRate; }
    public double getHoursWorked() { return hoursWorked; }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0)
            throw new IllegalArgumentException("Hourly rate cannot be negative.");
        this.hourlyRate = hourlyRate;
    }

    public void setHoursWorked(double hoursWorked) {
        if (hoursWorked < 0)
            throw new IllegalArgumentException("Hours worked cannot be negative.");
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String getType() {
        return "Part-Time";
    }
}
