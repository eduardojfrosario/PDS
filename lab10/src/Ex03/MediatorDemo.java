package Ex03;

public class MediatorDemo {
    public static void main(String[] args) {
        Mediator mediator = new ConcreteMediator();
        Programmer programmer1 = new Programmer("John",mediator);
        Programmer programmer2 = new Programmer("Matt",mediator);
        Programmer programmer3 = new Programmer("Kevin",mediator);
        programmer1.startProgramming();
        programmer1.startProgramming();
        programmer2.startProgramming();
        programmer3.startProgramming();
        programmer1.stopProgramming();
        programmer2.stopProgramming();
        programmer3.stopProgramming();
    }
}
