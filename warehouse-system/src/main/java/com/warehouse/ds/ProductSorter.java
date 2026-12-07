package com.warehouse.ds;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.warehouse.entity.Product;

public class ProductSorter {

    public enum SortField {
        PRICE, STOCK
    }

    public List<Product> insertionSort(List<Product> products, SortField field) {
        List<Product> copy = new ArrayList<>(products);
        Comparator<Product> comparator = (field == SortField.STOCK)
                ? Comparator.comparingInt(Product::getStock)
                : Comparator.comparingDouble(Product::getPrice);

        for (int i = 1; i < copy.size(); i++) {
            Product current = copy.get(i);
            int j = i - 1;

            while (j >= 0 && comparator.compare(copy.get(j), current) > 0) {
                copy.set(j + 1, copy.get(j));
                j--;
            }
            copy.set(j + 1, current);
        }
        return copy;
    }

    public List<Product> sortByPrice(List<Product> products) {
        return insertionSort(products, SortField.PRICE);
    }

    public List<Product> sortByStock(List<Product> products) {
        return insertionSort(products, SortField.STOCK);
    }
}