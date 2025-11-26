package prince;

public class NoRosesException extends Exception{
    @Override
    public String getMessage() {
        return "Сад роз пуст - смотреть не на что :(";
    }
}
