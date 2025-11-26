package prince;

public abstract class Character implements Action {
    protected final String name;
    protected Mood mood = Mood.NEUTRAL;

    protected Character(String name){
        this.name = name;
    }

    public abstract void act();

    @Override
    public final void perform(){
        act();
    }

    public Mood getMood() {
        return mood;
    }
    public void setMood(Mood mood){
        this.mood = mood;
    }

    @Override
    public String toString() {
        return name + "(" + mood +")";
    }
}

