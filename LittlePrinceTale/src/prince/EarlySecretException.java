package prince;

public class EarlySecretException extends RuntimeException{
    @Override
    public String getMessage() {
        return "Рано за секретом! Сначала надо посмотреть на розы";
    }
}
