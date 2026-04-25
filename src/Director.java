import java.util.Objects;

public class Director extends Person {
    private int numberOfShows;

    public Director( String name, String surname, Gender gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }

    public int getNumberOfShows() {
        return numberOfShows;
    }

    public void setNumberOfShows(int numberOfShows) {
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        Director director = (Director) obj;
        return getNumberOfShows() == director.getNumberOfShows();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getNumberOfShows());
    }
}
