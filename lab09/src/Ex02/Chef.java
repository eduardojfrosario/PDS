package Ex02;

public abstract class Chef {
    abstract boolean canCook(String order);
    abstract boolean cook(String order);
    abstract void setNext(Chef chef);

    protected Chef next;
}
