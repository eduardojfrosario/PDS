package Ex01;

public abstract class Container {
    private final String name;
    private final Portion portion;

    protected Container(String name, Portion portion) {
        this.name = name;
        this.portion = portion;
    }

    public static Container create(Portion portion) {
        switch (portion.getState()) {
            case Liquid:
                switch (portion.getTemperature()) {
                    case COLD:
                        return new PlasticBottle(portion);
                    default:
                        return new TermicBottle(portion);
                }
            case Solid:
                switch (portion.getTemperature()) {
                    case COLD:
                        return new PlasticBag(portion);
                    default:
                        return new TupperWare(portion);
                }
            default:
                System.out.println("Invalid Container");
                return null;
        }
    }

    @Override
    public String toString() {
        return  name + " with portion = " + portion;
    }
}
