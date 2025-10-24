package com.tiendaonline.models;
import com.tiendaonline.observers.Subject;
import java.util.HashMap;
import java.util.Map;

public class Inventory extends Subject {
    private Map<Product, Integer> stock = new HashMap<>();

    public void addStock(Product product, int quantity) {
        stock.put(product, stock.getOrDefault(product, 0) + quantity);
        notifyObservers("Stock actualizado: " + product.getDescription() + " -> " + stock.get(product));
    }

    public void reduceStock(Product product, int quantity) {
        if(stock.containsKey(product)) {
            int newStock = stock.get(product) - quantity;
            stock.put(product, Math.max(0, newStock));
            if(newStock <= 0) {
                notifyObservers("¡Stock agotado de: " + product.getDescription() + "!");
            } else {
                notifyObservers("Stock actualizado: " + product.getDescription() + " -> " + newStock);
            }
        }
    }

    public int getStock(Product product) {
        return stock.getOrDefault(product, 0);
    }

    public Map<Product, Integer> getAllStock() {
        return stock;
    }
}
