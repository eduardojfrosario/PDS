package Ex01;

public abstract class Portion {
    protected String name;
    protected Temperature temperature;
    protected State state;

    protected Portion(String name, Temperature temperature, State state) {
        this.name = name;
        this.temperature = temperature;
        this.state = state;
    }

    public Temperature getTemperature() {
        return this.temperature;
    };
    public State getState() {
        return this.state;
    };

    @Override
    public String toString() {

        return name + ": Temperature " + temperature + ", State " + state;
    }
}
