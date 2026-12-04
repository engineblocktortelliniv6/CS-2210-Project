/**
 * This class is used to print out information about orders, people, and products.
 * @author Nicholas Snyder
 * Created on October 28, 2026
 */

public class Reporter {

    /**
     * This method prints an order.
     * @param order the order that we want to print.
     */
    public void printOrder(Order order) {
        System.out.println("Order ID: " + order.getOrderID());
        System.out.println("Order Type: " + order.getOrderType());
        System.out.println("Order Date: " + order.getOrderDate());
        System.out.println("Order Status: " + order.getOrderStatus());
        System.out.println("Staff: " + order.getStaff().getName());
        System.out.println("Orderer: " + order.getOrderer().getName());
        System.out.println("Products: "); 
        ProductCatalogue catalogue = order.getProducts();
        for (int i = 0; i < catalogue.size(); i++) {
            System.out.print("  " + catalogue.get(i).getName());
            System.out.println();
        }
    }

    /**
     * This method gets the string of the information related to an order.
     * @param order the order that we want to extract the information of
     * @return the string with the information that we need
     */
    public String getOrderString(Order order) {
        String orderString = "";
        orderString += "Order ID: " + order.getOrderID() + "\n";
        orderString += "Order Type: " + order.getOrderType() + "\n";
        orderString += "Order Date: " + order.getOrderDate() + "\n";
        orderString += "Order Status: " + order.getOrderStatus() + "\n";
        orderString += "Staff: " + order.getStaff().getName() + "\n";
        orderString += "Orderer: " + order.getOrderer().getName() + "\n";
        orderString += "Products: ";
        ProductCatalogue catalogue = order.getProducts();
        for (int i = 0; i < catalogue.size(); i++) {
            orderString += "  " + catalogue.get(i).getName() + "\n";
        }
        return orderString;
    }

    /**
     * This method prints a product.
     * @param product the product that we want to print.
     */
    public void printProduct(Product product) {
        System.out.println("Product Name: " + product.getName());
        System.out.println("Product ID: " + product.getProductID());
        System.out.println("Product Price: " + product.getPrice());
    }

    /**
     * This method prints a person.
     * @param person the Person that we want to print
     */
    public void printPerson(Person person) {
        System.out.println("Person Name: " + person.getName());
        System.out.println("Person ID: " + person.getPersonId());
        System.out.println("Phone Number: " + person.getPhoneNumber());
    }

    /**
     * This method prints all of the orders inside of the order catalogue.
     * @param orderCatalogue the OrderCatalogue that we will print from
     */
    public void printOrders(OrderCatalogue orderCatalogue) {
        for (Order order : orderCatalogue.getCatalogue()) {
            printOrder(order);
        }
    }

    /**
     * Constructs a string that has all of the information related to all orders in an ordercatalogue
     * @param orderCatalogue the catalogue that we will extract the information from
     * @returns the string representing the information
     */
    public String getOrdersString(OrderCatalogue orderCatalogue) {
        String returnString = "";
        for (Order order : orderCatalogue.getCatalogue()) {
            returnString += getOrderString(order);
        }
        return returnString;
    }

    /**
     * This method prints all of the people inside of the person catalogue.
     * @param personCatalogue the PersonCatalogue that we will print from
     */
    public void printPeople(PersonCatalogue personCatalogue) {
        for (Person person : personCatalogue.getCatalogue()) {
            printPerson(person);
        }
    }

    /**
     * This method prints all of the products inside of the warehouse.
     * @param warehouse the Warehouse that we will print from
     */
    public void printWarehouseContents(Warehouse warehouse) {
        System.out.println(warehouse.getProducts());
    }

    /**
     * Prints all of the products offered by each Supplier.
     * This is the SECOND REPORT.
     * @param personCatalogue is the PersonCatalogue that we will print.
     */
    public void printProductsOffered(PersonCatalogue personCatalogue) {
        for (int i = 0; i < personCatalogue.size(); i++) {
            Person person = personCatalogue.get(i);
            if (person instanceof Supplier) {
                Supplier supplier = (Supplier) person;
                System.out.println("Supplier: " + supplier.getName());
                ProductCatalogue products = supplier.getProducts();
                for (int j = 0; j < products.size(); j++) {
                    printProduct(products.get(j));
                }
                System.out.println();
            }
        }
    }
}
