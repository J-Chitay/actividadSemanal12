package com.tiendaonline.decorators;
import com.tiendaonline.models.Product;

public class GiftWrapDecorator  extends ProductDecorator {
    public GiftWrapDecorator(Product product) { super(product); }

    @Override
    public String getDescription() { return product.getDescription() + " + Envoltorio de regalo"; }

    @Override
    public double getCost() { return product.getCost() + 5.0; }
}
