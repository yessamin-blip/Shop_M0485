package main;

import java.util.ArrayList;
import model.Product;
import model.Sale;
import java.util.Scanner;
import model.Amount;
import model.Client;
import model.Employee;
import model.Person;

public class Shop {

    private double cash = 100.00;
    private Amount cashProducts;
    private ArrayList<Product> inventory;
    private int numberProducts;
    private ArrayList<Sale> sales;
    private ArrayList<Person> persona;

    //crear un contador para q las ventas se guarden, pq no se estaban guardando en nada
    private int countSales;
    //Contador ventas sumar
    private double countTotalSales;

    final static double TAX_RATE = 1.04;

    //Inicializar 
    public Shop() {

        inventory = new ArrayList<Product>();

        //inicializar sales para q ya no sea null
        sales = new ArrayList<Sale>();

        countSales = 0;
        countTotalSales = 0;
    }

    public static void main(String[] args) {

        boolean exit = false;
        Shop shop = new Shop();
        shop.loadInventory();

        shop.initSession();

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
            System.out.println("9) Eliminar producto");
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

                case 9:
                    shop.deleteProduct();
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

    public void initSession() {
        Scanner scanner = new Scanner(System.in);
        boolean flag = false;

        while (!flag) {
            System.out.print("Introduzca el nombre del Empleado: ");
            String nameEmployee = scanner.nextLine();
            scanner = new Scanner(System.in);

            System.out.print("Introduzca el número de empleados: ");
            int idEmployee = scanner.nextInt();
            scanner = new Scanner(System.in);

            System.out.print("Introduzca contraseña: ");
            String pwd = scanner.nextLine();
            scanner = new Scanner(System.in);

            Employee empl = new Employee(nameEmployee);

            if (empl.login(idEmployee, pwd)) {

                System.out.println("Login correcto!");
                flag = true;

            } else {

                System.err.println("\nEl usuario o la contraseña son incorrectos!\n");
            }
        }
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

        /**
         * if(isInventoryFull()) { System.out.println("No se pueden a\u00f1adir
         * mas productos"); return; }*
         */
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre producto: ");
        String name = scanner.nextLine();

        for (int i = 0; i < inventory.size(); i++) {

            if (inventory.get(i).getName().equalsIgnoreCase(name) || inventory.get(i).getName() == null) {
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

        ArrayList<Product> productsInSale = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Realizar venta, escribir nombre cliente:");
        String nameClient = sc.nextLine();

        Client cliente = new Client(nameClient);
        double totalAmount = 0.0;
        String nameProduct = "";

        while (!nameProduct.equals("0")) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            nameProduct = sc.nextLine();

            if (nameProduct.equals("0")) {
                break;
            }

            Product product = findProduct(nameProduct);

            if (product != null && product.isAvailable()) {
                productsInSale.add(product);
                totalAmount += product.getPublicPrice().getValue();
                product.setStock(-1);

                if (product.getStock() <= 0) {
                    product.setAvailable(false);
                }
                System.out.println("Producto añadido con éxito");
            } else {
                System.out.println("Producto no encontrado o sin stock");
            }
        }

        totalAmount = totalAmount * TAX_RATE;
        Amount finalPrice = new Amount(totalAmount);

        boolean isPaid = cliente.pay(finalPrice);

        System.out.println("Venta realizada con éxito, total: " + finalPrice.toString());

        if (!isPaid) {
            System.out.println("Cliente debe: " + cliente.getBalance().toString());
        }
        sales.add(new Sale(cliente, productsInSale, finalPrice));
        this.cash += totalAmount;
        this.countTotalSales += totalAmount;
        this.countSales++;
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
                    System.out.println("Cliente: " + sale.getClient() + "\n" + sale.toString());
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

    public void deleteProduct() {

        Scanner sc = new Scanner(System.in);

        boolean flag = false;

        System.out.println("Ingresa el producto: ");

        String product = sc.nextLine();

        for (int i = 0; i < inventory.size(); i++) {

            if (inventory.get(i).getName().equalsIgnoreCase(product)) {

                inventory.remove(i);

                System.out.println("El producto ha sido eliminado con exito.\n");

                flag = true;

            }

        }
        if (!flag) {

            System.err.println("El producto no se encuentra en el inventario o no esta registrado!");

        }

    }

    /**
     * add a product to inventory
     *
     * @param product
     */
    public void addProduct(Product product) {
        /**
         * if (isInventoryFull()) { System.out.println("No se pueden a\u00f1adir
         * mas productos, se ha alcanzado el maximo de " + inventory.length);
         * return; }
         */

        inventory.add(numberProducts, product);
        numberProducts++;
    }

    /**
     * check if inventory is full or not
     *
     * @return true if inventory is full
     */
    /**
     * public boolean isInventoryFull() { if (numberProducts == 10) { return
     * true; } else { return false; } }*
     */
    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i) != null && inventory.get(i).getName().equals(name)) {
                return inventory.get(i);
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
