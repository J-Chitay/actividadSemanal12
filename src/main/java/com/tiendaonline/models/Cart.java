package com.tiendaonline.models;
import com.tiendaonline.observers.Subject;
import java.util.HashMap;
import java.util.Map;

public class Cart extends Subject{
    private Map<Product, Integer> items = new HashMap<>();

    public void addProduct(Product p, int quantity) {
        items.put(p, items.getOrDefault(p, 0) + quantity);
        notifyObservers("Agregado al carrito: " + quantity + "x " + p.getDescription() + ". Total: Q" + getTotal());
    }

    public void removeProduct(Product p) {
        if(items.containsKey(p)) {
            items.remove(p);
            notifyObservers("Eliminado del carrito: " + p.getDescription() + ". Total: Q" + getTotal());
        }
    }

    public double getTotal() {
        return items.entrySet().stream().mapToDouble(e -> e.getKey().getCost() * e.getValue()).sum();
    }

    public Map<Product, Integer> getItems() {
        return items;
    }
}
