package com.tiendaonline.decorators;
import com.tiendaonline.models.Product;

public class DiscountDecorator extends ProductDecorator {
    private double discountPercent;

    public DiscountDecorator(Product product, double discountPercent) {
        super(product);
        this.discountPercent = discountPercent;
    }

    @Override
    public String getDescription() { return product.getDescription() + " - Descuento " + discountPercent + "%"; }

    @Override
    public double getCost() { return product.getCost() * (1 - discountPercent / 100); }
}
