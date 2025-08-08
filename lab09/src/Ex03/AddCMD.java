package Ex03;

import java.util.Collection;

public class AddCMD extends CMD{
    public AddCMD(Collection<String> collection) {
        super(collection);
    }

    @Override
    public void execute(String str) {
        collection.add(str);
        changes.add(str);
    }

    @Override
    public void undo() {
        String elem = changes.pop();
        collection.remove(elem);
    }
}
