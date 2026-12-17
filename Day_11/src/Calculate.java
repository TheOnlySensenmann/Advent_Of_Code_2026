public class Calculate {
    public boolean plus;
    public long number;
    public boolean conditionUsed;
    public Condition condition;

    public Calculate(boolean plus, long number){
        this.plus = plus;
        this.number = number;
        condition = null;
        conditionUsed = false;
    }

    public Calculate(boolean plus, long number, Condition condition) {
        this.plus = plus;
        this.number = number;
        this.condition = condition;
        conditionUsed = condition != null;
    }

    public long calculateValue(long acc){
        if(conditionUsed && !condition.prove(acc)) return acc;

        if(plus) return acc + number;
        else return number - acc;
    }
}
