public class Rare extends LabubuConstructor {
    private String accessory;

    public Rare(String color, String gender, String name, String accessory) {
        super(color, gender, name);
        this.accessory = accessory;
    }

    @Override
    public String toString() {
        return "Rare Labubu | " + super.toString() + ", accessory: " + accessory;
    }
}