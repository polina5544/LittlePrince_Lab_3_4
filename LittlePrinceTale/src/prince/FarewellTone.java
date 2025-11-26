package prince;

public enum FarewellTone {
    CALM,TENDER,TEARFUL,WORRIED;

    public static FarewellTone random(){
        return values()[(int)(Math.random()*values().length)];
    }
}
