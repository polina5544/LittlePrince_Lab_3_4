package prince;

public record WheatFields(String color, int Swaying) {
    @Override
    public String toString() {
        return "Поле пшеницы цвета " + color + " ( колосья колышутся: " + Swaying + " )";
    }
}
