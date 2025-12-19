package edu.mce.subhiksha.mobileshop.utils;

import edu.mce.subhiksha.mobileshop.models.Mobile;

import java.util.function.Predicate;

public class PriceFilter implements Predicate<Mobile> {
    private Double price;
    public PriceFilter(Double price){
        this.price = price;
    }



    @Override
    public boolean test(Mobile mobile) {
        return !(mobile.getPrice() > price);
    }
}
