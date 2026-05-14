public class Legendery extends LabubuConstructor {
    private String clothes;

    public Legendery(String color, String gender, String name, String clothes) {
        super(color, gender, name);
        this.clothes = clothes;
    }

    @Override
    public String toString() {
        return "Legendary Labubu | " + super.toString() + ", clothes: " + clothes;
    }
}

