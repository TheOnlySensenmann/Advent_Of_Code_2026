import java.util.Objects;

public class Coordinate {
    private int i;
    private int j;

    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }

    public int getJ() {
        return j;
    }

    public void setJ(int j) {
        this.j = j;
    }

    public Coordinate(int i, int j) {
        this.i = i;
        this.j = j;
    }

    public Coordinate clone(){
        return new Coordinate(i,j);
    }

    public void goStep(int with){
        j++;
        while(j >= with){
            j -= with;
            i++;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Coordinate that = (Coordinate) o;
        return i == that.i && j == that.j;
    }

    @Override
    public int hashCode() {
        return Objects.hash(i, j);
    }
}
