package edu.mce.AZHAR.mobileshop.utils;

import edu.mce.AZHAR.mobileshop.models.Mobile;

import java.util.function.Predicate;

public class PriceFilter implements Predicate<Mobile> {
    private Double Price;

    public PriceFilter(Double Price) {
        this.Price = Price;
    }

    @Override
    public boolean test(Mobile mobile) {
        return mobile.getPrice() > Price;

    }

}