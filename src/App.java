
import controllers.BusquedaBinaria;
import models.Product;

public class App {
    public static void main(String[] args) throws Exception {
        
        Product[]  products= new Product[6];
        products[0] = new Product("Laptop", 10);
        products[1] = new Product("Smartphone", 20);
        products[2] = new Product("Headphones", 2);
        products[3] = new Product("Monitor", 5);
        products[4] = new Product("Keyboard", 15);
        products[5] = new Product("Laptod", 7);


        BusquedaBinaria binaria = new BusquedaBinaria();
        int stockToFind = 2;
        int indexResult = binaria.findProductByStock(products, stockToFind);

        if (indexResult != -1){
            System.out.println("\n\tSe encontro el producto");
            System.out.println("\tLa posicion es = " + indexResult);
        }else{
            System.out.println("\t\nNo hay producto con este stock = " + stockToFind);
        }

        Product result = binaria.findProductByStockN(products, indexResult);
        if (result !=  null) {
            System.out.println("\n\tSe ecnontro");
            System.out.println("\t"+result);
        }else{
            System.out.println("\n\tNo hay producto con este stock = " + stockToFind);
        }
    }
}
