package entities;

public abstract class MenuItem {
    private String name;

    public MenuItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Abstract method forcing subclasses to implement their own print logic
    public abstract void printDetails();
}
