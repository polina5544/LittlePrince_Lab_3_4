package prince;

import java.util.ArrayList;
import java.util.List;

public class LittlePrince extends Character {
    private final Rose myRose;
    private final List<Rose> gardenRoses;
    private final Fox fox;
    private boolean LookRoses = false;
    private final List<WheatFields> wheatFields = new ArrayList<>();

    public LittlePrince(Rose myRose, List<Rose> gardenRoses, Fox fox) {
        super("Маленький принц");
        this.myRose = myRose;
        this.gardenRoses = new ArrayList<>(gardenRoses);
        this.fox = fox;

        wheatFields.add(new WheatFields("золотого", 2));
        wheatFields.add(new WheatFields("солнечного", 3));
        wheatFields.add(new WheatFields("светло-оранжевого", 2));
    }

    public void ensureTamedFox() {
        if (!fox.isTamed()) fox.beTamed();
        System.out.println(name + " Так я приручил Лиса");
    }

    public void farewell(FarewellTone tone) {
        System.out.println(name + " : Час прощанья настал..");
        switch (tone) {
            case CALM: {
                System.out.println("Лис : Я буду плакать о тебе.");
                System.out.println(name + ": Ты сам виноват. Я не хотел, чтобы тебе было больно. ");
                System.out.println("Лис: Да, конечно. Но мне хорошо.");
            }

            case TENDER: {
                System.out.println("Лис : (тихо): Мне будет тебя не хватать...");
                System.out.println(name + "(мягко): Я ведь не хотел причинить тебе боль.");
            }

            case TEARFUL: {
                System.out.println("Лис (сквозь слезы): Я буду плакать о тебе!");
                System.out.println(name + "Но ведь ты сам хотел быть прирученным.");
            }

            case WORRIED: {
                System.out.println("Лис (волнуясь): Я переживаю за тебя...");
                System.out.println(name + " Я обещаю, мы еще встретимся, \"и как бы страноо эта фраза не звучала - любой конец - это хорошее начало\"");
            }
        }
        mood = Mood.THOUGHTFUL;
    }

    public void LookRoses() throws NoRosesException{
        if (gardenRoses.isEmpty()) throw new NoRosesException();

        System.out.println(name + " Осматривает сад роз...");
        System.out.println(name + " : Вы ничуть не похожи на мою розу...");
        System.out.println(name + " Моя роза - единственная в мире.");
        myRose.setSpecial(true);

        LookRoses = true;
        mood = Mood.HAPPY;
    }

    public void receiveSecret(){
        if (!LookRoses) throw new EarlySecretException();
        System.out.println(name + " возвращается проститься с Лисом.");
        System.out.println("Лис " + fox.secretForPrince());
    }

    public void recallWheat(){
        WheatFields memory = wheatFields.get((int)(Math.random()*wheatFields.size()));
        System.out.println(name + " вспоминает " + memory + ".");
    }

    @Override
    public void act() {
        ensureTamedFox();
        farewell(FarewellTone.random());
        System.out.println("Лис: Поди взгляни еще раз на розы. Вернешься - я дам тебе секрет.");

        try{
            LookRoses();
        } catch (NoRosesException e ){
            System.out.println(e.getMessage());
            mood = Mood.SAD;
            return;
        }

        receiveSecret();
        if (Math.random()<0.7) recallWheat();
    }
}
