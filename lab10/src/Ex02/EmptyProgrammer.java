package Ex02;

public class EmptyProgrammer extends Employee {
    public EmptyProgrammer() {
        this.name = "doesn't exist";
    }

    @Override
    public String getName() {
        return name;
    }
}
