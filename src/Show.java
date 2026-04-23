import java.util.ArrayList;

public class Show {
    private String title;
    private int duration;
    private Director director;
    private ArrayList<Actor> listOfActors = new ArrayList<>();

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public Show(String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public ArrayList<Actor> getListOfActors() {
        return listOfActors;
    }

    public void setListOfActors(ArrayList<Actor> listOfActors) {
        this.listOfActors = listOfActors;
    }

    public void printActors() {
        ArrayList<String> actors = new ArrayList<>();

        for(Actor actor : listOfActors) {
            actors.add(actor.getName() + " " + actor.getSurname() + " (" +actor.getHeight() + " см)");
        }

        System.out.println(actors);
    }

    public void addActorInList(Actor addedActor) {
        boolean isActorOnList = false;
        String nameAddedActor = addedActor.getName();
        String surnameAddedActor = addedActor.getSurname();
        int heightAddedActor = addedActor.getHeight();

        for(Actor actor : listOfActors) {
            if(
                nameAddedActor.equals(actor.getName()) &&
                surnameAddedActor.equals(actor.getSurname()) &&
                heightAddedActor == actor.getHeight()
            ) {
                isActorOnList = true;
                break;
            }
        }

        if(isActorOnList) {
            System.out.println("Актер не был добавлен. Такой актер уже есть в списке.");
        } else {
            listOfActors.add(addedActor);
            System.out.println("Актер был добавлен в список.");
        }
    }

    public void replaceActorInList(Actor newActor, String surnameReplacedActor) {
        int indexReplacedActor = -1;
        for(Actor actor : listOfActors) {
            if(surnameReplacedActor.equals(actor.getSurname())) {
                indexReplacedActor = listOfActors.indexOf(actor);
                break;
            }
        }

        if(indexReplacedActor > -1) {
            listOfActors.set(indexReplacedActor, newActor);
            System.out.println("Актер " + surnameReplacedActor + " был заменен на " + newActor.getSurname());
        } else {
            System.out.println("Актера с фамилией " + surnameReplacedActor + " нет в списке.");
        }
    }

}
