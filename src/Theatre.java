import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        Actor actor1 = new Actor("Крис", "Эванс", Gender.MALE, 184);
        Actor actor2 = new Actor("Марк", "Руффало", Gender.MALE, 173);
        Actor actor3 = new Actor("Крис", "Хемсворт", Gender.MALE, 190);

        Director director1 = new Director( "Энтони", "Руссо", Gender.MALE, 89);
        Director director2 = new Director( "Джо", "Руссо", Gender.MALE, 93);

        Person musicAuthor = new Person("Алан", "Сильвестри", Gender.MALE);
        Person choreographer = new Person("Чарльз", "Вуд", Gender.MALE);

        Show show = new Show("Мстители: Война бесконечности", 149, director1);
        show.addActorInList(actor1);
        show.addActorInList(actor2);
        show.addActorInList(actor3);
        show.printActors();

        String librettoText = "Отряд Мстителей атакует базу Гидры в Заковии, " +
                "чтобы вернуть скипетр Локи. Они сталкиваются с невиданной ранее защитой и новыми врагами — близнецами Максимофф";
        Opera opera = new Opera("Мстители: Эра Альтрона", 141, director2, musicAuthor, librettoText, 3);
        opera.addActorInList(actor1);
        opera.addActorInList(actor2);
        opera.printActors();
        opera.replaceActorInList(actor3, "Руффало");
        opera.printActors();
        opera.printLibrettoText();

        Ballet ballet = new Ballet("Мстители: Финал", 181, director2, musicAuthor, librettoText, choreographer);
        ballet.addActorInList(actor1);
        ballet.addActorInList(actor2);
        ballet.printActors();
        ballet.replaceActorInList(actor3, "Сильвестри");
        ballet.printLibrettoText();
    }
}
