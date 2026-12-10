package com.warehouse;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.warehouse.ds.OrderBST;
import com.warehouse.ds.ProductSorter;
import com.warehouse.entity.Order;
import com.warehouse.entity.Product;
import com.warehouse.repository.ProductRepository;
import com.warehouse.service.ProductService;

public class WarehouseSystemTests {

    // Test 1
    @Test
    public void testOrderBST() {

        OrderBST bst = new OrderBST();

        Order order1 = new Order(LocalDate.now(), 5, null);
        Order order2 = new Order(LocalDate.now(), 3, null);
        Order order3 = new Order(LocalDate.now(), 8, null);
        Order order4 = new Order(LocalDate.now(), 5, null);

        System.out.println(order1.getPriorityLevel());
        System.out.println(order2.getPriorityLevel());
        System.out.println(order3.getPriorityLevel());
        System.out.println(order4.getPriorityLevel());
        
        bst.insert(order1);
        bst.insert(order2);
        bst.insert(order3);
        bst.insert(order4);

        List<Order> result = bst.inorderTraversal();
        System.out.println("\nBST INORDER TRAVERSAL:");

        for (Order order : result) {
        System.out.println(order.getPriorityLevel());
        }

        System.out.println("Highest priority: " + bst.findHighest().getPriorityLevel());
        System.out.println("Lowest priority: " + bst.findLowest().getPriorityLevel());

        assertEquals(4, result.size());

        assertEquals(3, result.get(0).getPriorityLevel());
        assertEquals(5, result.get(1).getPriorityLevel());
        assertEquals(5, result.get(2).getPriorityLevel());
        assertEquals(8, result.get(3).getPriorityLevel());

        assertEquals(8, bst.findHighest().getPriorityLevel());
        assertEquals(3, bst.findLowest().getPriorityLevel());
    }

    // Test 2
    @Test
    public void testProductSorting() {

        ProductSorter sorter = new ProductSorter();

        Product product1 = new Product("Laptop", 1000.00, 5);
        Product product2 = new Product("Mouse", 25.00, 20);
        Product product3 = new Product("Keyboard", 75.00, 10);

        List<Product> products = List.of(
                product1, product2, product3
        );

        List<Product> priceSorted = sorter.sortByPrice(products);

        System.out.println("\nPRODUCTS SORTED BY PRICE:");

        for (Product product : priceSorted) {
        System.out.println(product.getPrice());
        }
        assertEquals(25.00, priceSorted.get(0).getPrice(), 0.01);
        assertEquals(75.00, priceSorted.get(1).getPrice(), 0.01);
        assertEquals(1000.00, priceSorted.get(2).getPrice(), 0.01);

        List<Product> stockSorted = sorter.sortByStock(products);
        System.out.println("\nPRODUCTS SORTED BY STOCK:");

        for (Product product : stockSorted) {
            System.out.println(product.getStock());
        } 
        assertEquals(5, stockSorted.get(0).getStock());
        assertEquals(10, stockSorted.get(1).getStock());
        assertEquals(20, stockSorted.get(2).getStock());

        assertSame(product1, products.get(0));
    }

    // Test 3
    @Test
    public void testProductService() {

        ProductRepository repository = mock(ProductRepository.class);

        ProductService service = new ProductService(repository);

        Product product1 = new Product("Laptop", 1000.00, 5);
        Product product2 = new Product("Mouse", 25.00, 20);
        Product product3 = new Product("Keyboard", 75.00, 10);

        List<Product> products = List.of(
                product1, product2, product3
        );

        when(repository.findAll()).thenReturn(products);

        List<Product> priceSorted = service.getSortedProducts("price");

        assertEquals(25.00, priceSorted.get(0).getPrice(), 0.01);
        assertEquals(75.00, priceSorted.get(1).getPrice(), 0.01);
        assertEquals(1000.00, priceSorted.get(2).getPrice(), 0.01);

        List<Product> stockSorted = service.getSortedProducts("stock");

        assertEquals(5, stockSorted.get(0).getStock());
        assertEquals(10, stockSorted.get(1).getStock());
        assertEquals(20, stockSorted.get(2).getStock());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            service.getSortedProducts("name");
        });
        assertEquals(IllegalArgumentException.class, exception.getClass());

        verify(repository, times(3)).findAll();
    }
}
