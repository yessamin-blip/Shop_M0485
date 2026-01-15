package main;

import model.Product;
import model.Sale;
import java.util.Scanner;
import model.Amount;

public class Shop {

    private double cash = 100.00;
    private Amount cashProducts;
    private Product[] inventory;
    private int numberProducts;
    private Sale[] sales;

    //crear un contador para q las ventas se guarden, pq no se estaban guardando en nada
    private int countSales;
    //Contador ventas sumar
    private double countTotalSales;

    final static double TAX_RATE = 1.04;

    //Inicializar 
    public Shop() {

        inventory = new Product[10];

        //inicializar sales para q ya no sea null
        sales = new Sale[10];

        countSales = 0;
        countTotalSales = 0;
    }

    public static void main(String[] args) {

        boolean exit = false;
        Shop shop = new Shop();
        shop.loadInventory();

        //Colocar opcion y el scanner dentro del do para que imprima el menú hasta q el usuario de exit   
        do {

            Scanner scanner = new Scanner(System.in);
            int opcion = 0;

            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) A\u00f1adir stock");
            System.out.println("4) Marcar producto proxima caducidad");
            System.out.println("5) Ver inventario");
            System.out.println("6) Venta");
            System.out.println("7) Ver ventas");
            System.out.println("8) Ver total de ventas");
            System.out.println("10) Salir programa");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;

                case 2:
                    shop.addProduct();
                    break;

                case 3:
                    shop.addStock();
                    break;

                case 4:
                    shop.setExpired();
                    break;

                case 5:
                    shop.showInventory();
                    break;

                case 6:
                    shop.sale();
                    break;

                case 7:
                    shop.showSales();
                    break;

                case 8:
                    shop.totalSales();
                    break;

                case 10:
                    exit = true;
                    break;
            }

        } while (!exit);

    }

    /**
     * load initial inventory to shop
     */
    //añadir los precios al publico 
    public void loadInventory() {
        addProduct(new Product("Manzana", cashProducts = new Amount(2.50), cashProducts = new Amount(10.00), true, 10));
        addProduct(new Product("Pera", cashProducts = new Amount(3.50), cashProducts = new Amount(20.00), true, 20));
        addProduct(new Product("Hamburguesa", cashProducts = new Amount(4.50), cashProducts = new Amount(30.00), true, 30));
        addProduct(new Product("Fresa", cashProducts = new Amount(6.50), cashProducts = new Amount(5.00), true, 20));
    }

    /**
     * show current total cash
     */
    private void showCash() {

        Amount amount = new Amount(cash);
        System.out.println("Dinero actual: " + amount.toString());

    }

    /**
     * add a new product to inventory getting data from console
     */
    public void addProduct() {

        boolean flag = false;

        if(isInventoryFull()) {
            System.out.println("No se pueden a\u00f1adir mas productos");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre producto: ");
        String name = scanner.nextLine();

        for(int i = 0; i < inventory.length; i++) {

            if (inventory[i].getName().equalsIgnoreCase(name) || inventory[i].getName() == null) {
                System.out.println("El producto ya esta registrado en la tienda.");
                flag = true;
            }
            break;
        }

        
        
        
        
        while (!flag) {
            System.out.print("Precio mayorista: ");
            double wholesalerPrice = scanner.nextDouble();
            System.out.print("Stock: ");
            int stock = scanner.nextInt();
            System.out.print("Precio al por menor: ");
            double publicPrice = scanner.nextDouble();
            addProduct(new Product(name, cashProducts = new Amount(publicPrice), cashProducts = new Amount(wholesalerPrice), true, stock));

            return;

        }

    }

    /**
     * add stock for a specific product
     */
    public void addStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();
        Product product = findProduct(name);

        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product
            product.setStock(stock);
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getStock());

        } else {
            System.out.println("No se ha encontrado el producto con nombre " + name);
        }
    }

    /**
     * set a product as expired
     */
    private void setExpired() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();

        Product product = findProduct(name);

        if (product != null) {

            product.expire();
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getPublicPrice());

        }
    }

    /**
     * show all inventory
     */
    public void showInventory() {
        System.out.println("Contenido actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product.toString());
                //System.out.println(product.getName() + ": " + product.getStock() + "/u." + "|| Precio: " + product.getPublicPrice());
            }
        }
    }

    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name
        Scanner sc = new Scanner(System.in);
        System.out.println("Realizar venta, escribir nombre cliente");
        String client = sc.nextLine();

        // sale product until input name is not 0
        double totalAmount = 0.0;
        String name = "";
        int count = 0;
        Product[] productSale = new Product[10];

        while (!name.equals("0")) {
            
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            name = sc.nextLine();

            if (name.equals("0")) {
                break;
            }
            Product product = findProduct(name);
            boolean productAvailable = false;

            if (product != null && product.isAvailable()) {
                productAvailable = true;
                count++;

                if (count < productSale.length) {
                    productSale[count] = product;
                }

                totalAmount += product.getPublicPrice().getValue(); //Cambiar pq es un tipo AMount sumando con un Double
                product.setStock(product.getStock() - 1);
                // if no more stock, set as not available to sale
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }
                System.out.println("Producto a\u00f1adido con Ã©xito");
            }

            if (!productAvailable) {
                System.out.println("Producto no encontrado o sin stock");
            }
         
        }

        // show cost total
        //guardar la venta en el array de sales, asi el contador se incrementa y asi las ventas quedaran  guardadas
        Sale newSale = new Sale(client, productSale, cashProducts = new Amount(totalAmount));

        sales[countSales] = newSale;// newSale es una venta; entonces Sale añade la lista de la venta y el contador COUNTSALES incrementa
        countSales++;

        countTotalSales += totalAmount;
        totalAmount = totalAmount * TAX_RATE;

        cash += totalAmount;
        Amount amount = new Amount(totalAmount);
        System.out.println("Venta realizada con exito, total: " + amount.toString());

    }

    /**
     * show all sales
     */
    private void showSales() {

        //El bucle for (Sale sale : sales) recorre todo el array de ventas,
        //independientemente de cuántas ventas hayas realizado. Si el array 
        //tiene capacidad para 10 ventas pero solo has hecho 2, las otras 8 
        //posiciones contienen un valor null
        boolean flag = false;

        // Comprobacion si hay algo que mostrar
        if (countSales != 0) {
            System.out.println("Lista de ventas:");
            for (Sale sale : sales) {
                //Comprobacion de que no sea null para que se ejecute
                if (sale != null) {
                    System.out.println("Cliente: "+ sale.getClient() + "\n" + sale.toString());
                    flag = true;
                }
            }
        }

        if (!flag) {
            System.out.println("La lista de ventas esta vacia.");
        }

    }

    private void totalSales() {

        boolean flag = false;

        Amount amount = new Amount(countTotalSales);
        if (countSales != 0) {
            System.out.println("\nEl total de ventas hoy: " + amount.toString());
            flag = true;
        }

        if (!flag) {
            System.out.println("Todavia no se ha realizando ninguna venta.");
        }

    }

    /**
     * add a product to inventory
     *
     * @param product
     */
    public void addProduct(Product product) {
        if (isInventoryFull()) {
            System.out.println("No se pueden a\u00f1adir mas productos, se ha alcanzado el maximo de " + inventory.length);
            return;
        }

        inventory[numberProducts] = product;
        numberProducts++;
    }

    /**
     * check if inventory is full or not
     *
     * @return true if inventory is full
     */
    public boolean isInventoryFull() {
        if (numberProducts == 10) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] != null && inventory[i].getName().equals(name)) {
                return inventory[i];
            }
        }
        return null;
    }

    /**
     * public Product setPriceExpire() {
     *
     * for (int i = 0; i < inventory.length; i++) {
     *
     * if (!inventory[i].getName().equalsIgnoreCase(product.getName())) {
     *
     * System.out.println("El producto no se esta registrado en la tienda."); }
     *
     * product.expire(inventory[i].getPublicPrice()); }
     *
     * }
     *
     */
}
