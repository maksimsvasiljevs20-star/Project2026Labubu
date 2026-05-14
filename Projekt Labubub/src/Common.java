public class Common extends LabubuConstructor {
    private String eyecolor;

    public Common(String color, String gender, String name, String eyecolor) {
        super(color, gender, name);
        this.eyecolor = eyecolor;
    }

    @Override
    public String toString() {
        return "Common Labubu | " + super.toString() + ", eye color: " + eyecolor;
    }
}
