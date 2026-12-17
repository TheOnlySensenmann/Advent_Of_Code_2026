public class Condition {
    public boolean greater;
    public long number;

    public Condition(boolean greater, long number){
        this.greater = greater;
        this.number = number;
    }

    public Condition (String line){
        greater = line.charAt(0) == '>';
        number = Integer.parseInt(line.substring(2));
    }

    public boolean prove(long acc){
        if(greater) return acc > number;
        else return acc < number;
    }
}
