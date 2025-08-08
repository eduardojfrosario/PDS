package Ex02;

public class Cake {

    private Shape shape = Shape.CIRCLE;
    private String cakeLayer;
    private int numCakeLayers = 1;
    private Cream midLayerCream;
    private Cream topLayerCream;
    private Topping topping;
    private String message;

    private String cakeType;

    public Cake(String cakeType) {
        this.cakeType = cakeType;
    }

    public String getCakeType() {
        return cakeType;
    }

    public void setCakeType(String cakeType) {
        this.cakeType = cakeType;
    }

    public Shape getShape() {
        return shape;
    }

    public void setShape(Shape shape) {
        this.shape = shape;
    }

    public String getCakeLayer() {
        return cakeLayer;
    }

    public void setCakeLayer(String cakeLayer) {
        this.cakeLayer = cakeLayer;
    }

    public int getNumCakeLayers() {
        return numCakeLayers;
    }

    public void setNumCakeLayers(int numCakeLayers) {
        this.numCakeLayers = numCakeLayers;
    }

    public Cream getMidLayerCream() {
        return midLayerCream;
    }

    public void setMidLayerCream(Cream midLayerCream) {
        this.midLayerCream = midLayerCream;
    }

    public Cream getTopLayerCream() {
        return topLayerCream;
    }

    public void setTopLayerCream(Cream topLayerCream) {
        this.topLayerCream = topLayerCream;
    }

    public Topping getTopping() {
        return topping;
    }

    public void setTopping(Topping topping) {
        this.topping = topping;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void addCakeLayer() {
        this.numCakeLayers += 1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append(getCakeType() + " " + " cake with " + getNumCakeLayers() + " layers, " + getShape() + " shape, ");

        if (midLayerCream != null) {
            sb.append( " with " + getMidLayerCream() + " cream, ");
        }

        if (cakeLayer != null) {
            sb.append( " with " + getCakeLayer() + " layer, ");
        }

        if (topLayerCream != null) {
            sb.append(" with " + getTopLayerCream() + " top layer cream, ");
        }

        if (topping != null) {
            sb.append(" with " + getTopping() + " topping, ");
        }

        if (message != null) {
            sb.append(". " + "Message says: " + getMessage());
        }

        return sb.toString();
    }
}
