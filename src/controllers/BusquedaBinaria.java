package controllers;

import models.Product;

public class BusquedaBinaria {

    

    public int findProductByStock(Product[] products, int clave){

        sortProductByStock(products);

        int bajo = 0;
        int alto = products.length -1;

        while( bajo <= alto){
            int centro = (bajo + alto)/2;
            if (products[centro].getStock() == clave){
                return centro;
            }
            if(products[centro].getStock()>clave){
                alto = centro - 1;
            }else{
                bajo = centro +1;
            }
        }
        return -1;
    }



    private void sortProductByStock(Product[] products){
        for( int i = 0; i <products.length -1;i++){
            for(int j = 0;  j< products.length -i -1; j++){
                if(products[j].getStock() > products[j + 1].getStock()){
                    Product aux = products[j];
                    products[j] = products[j +1];
                    products[j+1] =aux;
                }
            }
        }
    }

    public Product findProductByStockN(Product[] products, int clave) {
        int index = findProductByStock(products, clave);
        
        if (index != -1) {
            return products[index];
        }
        return null;
    }
}