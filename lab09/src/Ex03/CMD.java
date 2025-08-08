package Ex03;

import java.util.Collection;
import java.util.Stack;

public abstract class CMD {
    protected Collection<String> collection;
    protected Stack<String> changes;

    public CMD(Collection<String> collection) {
        this.collection = collection;
        changes = new Stack<>();
    }

    abstract void execute(String str);
    abstract void undo();

}
