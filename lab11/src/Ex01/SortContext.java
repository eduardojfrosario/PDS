package Ex01;
import java.util.List;

public class SortContext {
    private SortStrategy strategy;

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void executeStrategy(List<MobilePhone> mobiles, String sortBy) {
        strategy.sort(mobiles, sortBy);
    }
}
