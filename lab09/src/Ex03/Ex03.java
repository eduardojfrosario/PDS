package Ex03;

import java.util.ArrayList;
import java.util.Collection;

public class Ex03 {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();
        CollectionControler controler = new CollectionControler();
        CMD addToCol = new AddCMD(collection);
        CMD remFromCol = new RemoveCMD(collection);

        controler.setCommand(addToCol);
        System.out.println(collection);

        controler.execute("Hello");
        System.out.println(collection);

        controler.execute("World");
        System.out.println(collection);

        controler.undo();
        System.out.println(collection);

        controler.setCommand(remFromCol); controler.execute("Hello");
        System.out.println(collection);

        controler.undo();
        System.out.println(collection);
    }
}
