import prince.Fox;
import prince.LittlePrince;
import prince.Rose;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Rose myRose = new Rose("Алая");

        List<Rose> garden = Arrays.asList(
                new Rose("Белая"),
                new Rose("Желтая"),
                new Rose("Розовая"),
                new Rose("Красная")
        );

        Fox fox = new Fox();
        LittlePrince prince = new LittlePrince(myRose,garden,fox);

        System.out.println("СЦЕНА: Прощание с лисом");
        prince.perform();
        fox.perform();

        System.out.println("Итог:");
        System.out.println("Роза принца: " + myRose);
        System.out.println("Настроение принца : " + prince.getMood());


    }
}
