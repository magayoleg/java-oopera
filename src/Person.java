import java.util.Objects;

public class Person {
    private String name;
    private String surname;
    private Gender gender;

    public Person( String name, String surname, Gender gender) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return this.name + " " + this.surname;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return Objects.equals(getName(), person.getName()) && Objects.equals(getSurname(), person.getSurname()) && getGender() == person.getGender();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getSurname(), getGender());
    }
}