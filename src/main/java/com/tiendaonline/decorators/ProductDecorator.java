package com.tiendaonline.decorators;
import com.tiendaonline.models.Product;

public abstract class ProductDecorator implements Product{
    protected Product product;

    public ProductDecorator(Product product) { this.product = product; }
}
