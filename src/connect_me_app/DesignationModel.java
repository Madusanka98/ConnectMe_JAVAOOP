package connect_me_app;

// 🟢 Class used to represent a Designation object
public class DesignationModel {
    private int id;             // 🟢 Encapsulated field
    private String name;        // 🟢 Encapsulated field

    // Constructor (Object creation)
    public DesignationModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Public Getters & Setters for encapsulation
    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

