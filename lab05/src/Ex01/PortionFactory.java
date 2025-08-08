package Ex01;

public class PortionFactory {
    public static Portion create(String type, Temperature temperature) {
        switch (type) {
            case "Meat":
                if (temperature == Temperature.WARM)
                    return new Pork();
                else
                    return new Tuna();
            case "Beverage":
                if (temperature == Temperature.WARM)
                    return new Milk();
                else
                    return new FruitJuice();
            default:
                System.out.println("Invalid Food Type");
                return null;
        }
    }

    public Portion create(String type, Temperature temperature, String fruit) {
        if (type.equals("Beverage") && temperature == Temperature.COLD) {
            return new FruitJuice(fruit);
        }
        System.out.println("Invalid Food Type");
        return null;
    }
}
