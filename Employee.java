/**
 * Abstract parent of all employee types.
 * Demonstrates: abstraction (abstract methods), encapsulation (private fields
 * with validating setters), and is the base for inheritance and polymorphism.
 */
public abstract class Employee {

    private final String id;          // digits only, e.g. "1001"
    private String name;
    private Department department;
    private int age;
    private String position;

    public Employee(String id, String name, Department department, int age, String position) {
        if (id == null || !id.trim().matches("\\d+"))
            throw new IllegalArgumentException("Employee ID must be a valid integer.");
        this.id = id.trim();
        setName(name);
        setDepartment(department);
        setAge(age);
        setPosition(position);
    }

    // ---------- getters ----------
    public String getId() { return id; }
    public String getName() { return name; }
    public Department getDepartment() { return department; }
    public int getAge() { return age; }
    public String getPosition() { return position; }

    // ---------- setters (validate so bad data never enters the object) ----------
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name.trim();
    }

    public void setDepartment(Department department) {
        if (department == null)
            throw new IllegalArgumentException("Department cannot be empty.");
        this.department = department;
    }

    public void setAge(int age) {
        if (age <= 0)
            throw new IllegalArgumentException("Age must be a positive integer.");
        this.age = age;
    }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty())
            throw new IllegalArgumentException("Position cannot be empty.");
        this.position = position.trim();
    }

    // ---------- abstract behaviour: every subclass must define these ----------
    /** Monthly salary, calculated according to the employee's actual type. */
    public abstract double calculateSalary();

    /** "Full-Time" or "Part-Time". */
    public abstract String getType();
}
