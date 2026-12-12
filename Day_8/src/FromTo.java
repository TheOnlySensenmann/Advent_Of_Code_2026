import java.util.Objects;

public class FromTo {
    private long from;
    private long to;

    public long getFrom() {
        return from;
    }

    public void setFrom(long from) {
        this.from = from;
    }

    public long getTo() {
        return to;
    }

    public void setTo(long to) {
        this.to = to;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FromTo fromTo = (FromTo) o;
        return from == fromTo.from && to == fromTo.to;
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }

    public FromTo(long from, long to) {
        this.from = from;
        this.to = to;
    }
}
