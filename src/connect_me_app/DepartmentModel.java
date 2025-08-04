package connect_me_app;

// 🟢 Class represents a Department object
public class DepartmentModel {
    // 🟢 Encapsulation: Use private fields
    private int id;
    private String name;

    // Constructor (Object creation)
    public DepartmentModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 🟢 Public getters (Controlled access)
    public int getId() { return id; }
    public String getName() { return name; }

    // 🟢 Setters (optional for updating data)
    public void setName(String name) { this.name = name; }
}

