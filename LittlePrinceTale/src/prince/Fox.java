package prince;

public class Fox extends Character {
    private boolean tamed;

    public Fox() {
        super("Лис");
    }

    public void beTamed() {
        if (!tamed) {
            tamed = true;
            System.out.println("Лис: Пожалуйста, приручи меня. -->> Лис приручен");
            mood = Mood.HAPPY;
        }
    }

    public boolean isTamed(){
        return tamed;
    }

    public String secretForPrince(){
        return "Секрет: Зорко одно лишь сердце. Самого главного глазами не увидишь..";
    }

    @Override
    public void act() {
        System.out.println("Лис тихо смотрит и ждет прощанья..");
    }
}

