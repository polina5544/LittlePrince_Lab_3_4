package prince;

import java.util.Objects;

public class Rose {
    private final String color;
    private boolean special;

    public Rose(String color){
        this.color = color;
    }

    public boolean isSpecial(){
        return special;
    }

    public void setSpecial(boolean special){
        this.special = special;
    }

    @Override
    public String toString() {
        return color + " роза" + (special? "(единственная в мире для него)": "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Rose r)) return false;
        return special == r.special && Objects.equals(color,r.color);
    }

    @Override
    public int hashCode() {
       return Objects.hash(color,special);
    }
}
