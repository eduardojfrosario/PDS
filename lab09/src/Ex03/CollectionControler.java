package Ex03;

public class CollectionControler {
    CMD command;

    public void setCommand(CMD command) {
        this.command = command;
    }

    public void execute(String str) {
        command.execute(str);
    }

    public void undo() {
        command.undo();
    }
}
