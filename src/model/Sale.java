package model;

import java.util.ArrayList;

public class Sale {

    private Client client;
    private ArrayList<Product> products;
    private Amount amount;

    public Sale(Client client, ArrayList<Product> products, Amount amount) {
        
        this.client = client;

        this.products = products;

        this.amount = amount;

    }

    public Client getClient() {
        return client;
    }

    public Amount getAmount() {
        return amount;
    }
    
    

    public ArrayList<Product> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        String info = "";
        for (Product product : products) {
            if (product != null) {
                info += product.getName() + ", ";
            }
        }
        return "Sale{client=" + client.getName() + " || products=" + info + " || amount=" + amount + "}";
    }
}

/**
 * @Override public String toString() { String productsInfo = ""; for(Product
 * product : products){ productsInfo += product.getName() + ", "; }
 *
 * String output = "Sale:\n " + "-Client: " + client + "\n" + "-Products:
 * "+productsInfo;
 *
 * return output; }
 *
 */
