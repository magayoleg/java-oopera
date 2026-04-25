import java.util.Objects;

public class Actor extends Person {
    private int height;

    public Actor( String name, String surname, Gender gender, int height) {
        super(name, surname, gender);
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return super.toString() + " (" +this.getHeight() + " см)";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Actor actor)) return false;
        if (!super.equals(obj)) return false;
        return getHeight() == actor.getHeight();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getHeight());
    }
}

