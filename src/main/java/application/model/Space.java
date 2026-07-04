package application.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Space {
    private Integer actual;
    private final int excpected;
    private final boolean fixed;


    public Space(int excpected, boolean fixed) {
        this.excpected = excpected;
        this.fixed = fixed;
        if (fixed) {
            actual = excpected;
        }
    }

    public void setActual(Integer actual) {
        if (fixed) return;
        this.actual = actual;
    }

    public void clearSpace(){
        setActual(null);
    }
}
