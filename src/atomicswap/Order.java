package atomicswap;

public class Order {

    private int id;
    private String asset;
    private String network;
    private double price;
    private double quantity;
    private String type;

    public Order(int id, String asset, String network,
                 double price, double quantity, String type) {

        this.id = id;
        this.asset = asset;
        this.network = network;
        this.price = price;
        this.quantity = quantity;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getAsset() {
        return asset;
    }

    public String getNetwork() {
        return network;
    }

    public double getPrice() {
        return price;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getType() {
        return type;
    }
}
