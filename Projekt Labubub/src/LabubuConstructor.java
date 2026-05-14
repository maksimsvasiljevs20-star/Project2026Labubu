public class LabubuConstructor {
    protected String color;
    protected String gender;
    protected String name;

    public LabubuConstructor(String color, String gender, String name) {
        this.color = color;
        this.gender = gender;
        this.name = name;
    }

    @Override
    public String toString() {
        return "name: " + name + ", color: " + color + ", gender: " + gender;
    }
}
