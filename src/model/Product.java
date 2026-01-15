package model;

public class Product {

    //cambiar la el tipo de la variable a (Amount)
    private int id;
    private String name;
    private Amount publicPrice;
    private Amount wholesalerPrice;
    private boolean available;
    private int stock;
    private static int totalProducts;


    static double EXPIRATION_RATE = 0.60;

    public Product(String name, Amount publicPrice, Amount wholesalerPrice, boolean available, int stock) {
        super();
        this.id = totalProducts + 1;
        this.name = name;
        //añadir el precio al publico
        this.publicPrice = publicPrice;
        this.wholesalerPrice = wholesalerPrice;
        this.available = available;
        this.stock = stock;
        totalProducts++;
    }

    //cambias los tipos a Amount
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Amount getPublicPrice() {
        return publicPrice;
    }

    public void setPublicPrice(Amount publicPrice) {
        this.publicPrice = publicPrice;
    }

    public Amount getWholesalerPrice() {
        return wholesalerPrice;
    }

    public void setWholesalerPrice(Amount wholesalerPrice) {
        this.wholesalerPrice = wholesalerPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock += stock;
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public static void setTotalProducts(int totalProducts) {
        Product.totalProducts = totalProducts;
    }

    
    public void expire() {
        EXPIRATION_RATE = 0.2;
        
        double publicValue = this.getPublicPrice().getValue() * EXPIRATION_RATE;
        this.publicPrice = new Amount(publicValue);
                
    }
    
    
    
    @Override

    public String toString() {
        return "Product{" + "id=" + id + ", name=" + name + ", publicPrice=" + publicPrice + ", wholesalerPrice=" + wholesalerPrice + ", available=" + available + ", stock=" + stock + '}';
    }

}
