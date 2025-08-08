package Ex03;

import java.util.ArrayList;
import java.util.List;

public class ConcreteMediator implements Mediator {
    private final List<Programmer> programmersQueue;
    private boolean canProgram;

    public ConcreteMediator() {
        this.programmersQueue = new ArrayList<>();
        canProgram = true;
    }

    @Override
    public void notify(Programmer programmer, String event) {
        boolean isProgramming = programmer.isProgramming();
        if (event.equals("start")) {
            if (canProgram) {
                System.out.println(programmer + " is programming");
                canProgram = false;
                programmer.setProgramming(true);
            } else if (isProgramming) {
                System.out.println(programmer + " is already programming");
            }
            else {
                programmersQueue.add(programmer);
                System.out.println(programmer + " added to queue");
                System.out.println("Waiting " + programmersQueue);
            }

        } else {
            if (canProgram || !isProgramming) {
                System.out.println(programmer + " isn't programming");
            } else {
                System.out.println(programmer + " stopped programming");
                programmer.setProgramming(false);
                if (!programmersQueue.isEmpty()) {
                    Programmer newProgrammer = programmersQueue.getFirst();
                    programmersQueue.removeFirst();
                    newProgrammer.setProgramming(true);
                    System.out.println(newProgrammer + " is Programming");
                    System.out.println("Waiting " + programmersQueue);
                } else {
                    canProgram = true;
                }
            }
        }
    }
}