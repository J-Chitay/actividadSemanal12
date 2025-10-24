package com.tiendaonline.decorators;
import com.tiendaonline.models.Product;

public class WarrantyDecorator extends ProductDecorator {
    public WarrantyDecorator(Product product) { super(product); }

    @Override
    public String getDescription() { return product.getDescription() + " + Garantía extendida"; }

    @Override
    public double getCost() { return product.getCost() * 1.10; }
}
