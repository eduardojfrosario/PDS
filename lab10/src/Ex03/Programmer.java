package Ex03;

public class Programmer {
    private final String name;
    private boolean isProgramming;
    private Mediator mediator;

    public Programmer(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
        isProgramming = false;
    }

    public String getName() {
        return name;
    }

    public void setProgramming(boolean programming) {
        isProgramming = programming;
    }

    public boolean isProgramming() {
        return isProgramming;
    }

    public void startProgramming() {
        mediator.notify(this, "start");
    }

    public void stopProgramming() {
        mediator.notify(this, "end");
    }

    @Override
    public String toString() {
        return name;
    }
}
