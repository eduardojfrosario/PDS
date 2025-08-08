package Ex03;

import java.util.Collection;

public class RemoveCMD extends CMD {

    public RemoveCMD(Collection<String> collection) {
        super(collection);
    }

    @Override
    public void execute(String str) {
        collection.remove(str);
        changes.add(str);
    }

    @Override
    public void undo() {
        String elem = changes.pop();
        collection.add(elem);
    }
}
