/**
 * A company department: an ID and a name.
 * Concrete class. The ready-made departments (IT, Finance, ...) extend it,
 * and any other department (e.g. "Legal") is a plain Department.
 */
public class Department {

    private final String id;
    private String name;

    public Department(String id, String name) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("Department ID cannot be empty.");
        this.id = id.trim();
        setName(name);
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Department name cannot be empty.");
        this.name = name.trim();
    }

    /** Shown in JComboBox lists. */
    @Override
    public String toString() {
        return name;
    }
}
