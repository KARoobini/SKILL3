package com.klu.SKILL3;

import java.util.List;

import com.klu.dao.ProductDao;
import com.klu.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDao pdao = new ProductDao();

        /* -------------------------------------------------
         * 1. Insert products
         * ------------------------------------------------- */
        pdao.addProduct(new Product(201, "Laptop", 55000, "Electronics", 10));
        pdao.addProduct(new Product(202, "Mouse", 500, "Electronics", 25));
        pdao.addProduct(new Product(203, "Keyboard", 1200, "Electronics", 15));
        pdao.addProduct(new Product(204, "Chair", 3500, "Furniture", 5));
        pdao.addProduct(new Product(205, "Table", 7000, "Furniture", 3));
        pdao.addProduct(new Product(206, "Bottle", 300, "Kitchen", 20));

        /* -------------------------------------------------
         * 2. Sort by price
         * ------------------------------------------------- */
        System.out.println("\nProducts sorted by price (ASC):");
        List<Product> asc = pdao.sortByPriceAsc();
        asc.forEach(System.out::println);

        System.out.println("\nProducts sorted by price (DESC):");
        List<Product> desc = pdao.sortByPriceDesc();
        desc.forEach(System.out::println);

        /* -------------------------------------------------
         * 3. Sort by quantity (highest first)
         * ------------------------------------------------- */
        System.out.println("\nProducts sorted by quantity (DESC):");
        List<Product> qty = pdao.sortByQuantityDesc();
        qty.forEach(System.out::println);

        /* -------------------------------------------------
         * 4. Pagination
         * ------------------------------------------------- */
        System.out.println("\nFirst 3 products:");
        List<Product> page1 = pdao.getProductsWithPagination(0, 3);
        page1.forEach(System.out::println);

        System.out.println("\nNext 3 products:");
        List<Product> page2 = pdao.getProductsWithPagination(3, 3);
        page2.forEach(System.out::println);

        /* -------------------------------------------------
         * 5. Aggregate functions
         * ------------------------------------------------- */
        System.out.println("\nTotal products count: " + pdao.countAllProducts());
        System.out.println("Products with quantity > 0: " + pdao.countAvailableProducts());

        System.out.println("\nCount grouped by category:");
        pdao.countByCategory();

        System.out.println("\nMinimum and Maximum price:");
        pdao.minMaxPrice();

        /* -------------------------------------------------
         * 6. GROUP BY category
         * ------------------------------------------------- */
        System.out.println("\nProducts grouped by category:");
        pdao.groupByCategory();

        /* -------------------------------------------------
         * 7. Filter by price range
         * ------------------------------------------------- */
        System.out.println("\nProducts between 1000 and 10000:");
        List<Product> range = pdao.getProductsByPriceRange(1000, 10000);
        range.forEach(System.out::println);

        /* -------------------------------------------------
         * 8. LIKE queries
         * ------------------------------------------------- */
        System.out.println("\nNames starting with 'L':");
        pdao.nameStartsWith("L").forEach(System.out::println);

        System.out.println("\nNames ending with 'e':");
        pdao.nameEndsWith("e").forEach(System.out::println);

        System.out.println("\nNames containing 'top':");
        pdao.nameContains("top").forEach(System.out::println);

        System.out.println("\nNames with length = 5:");
        pdao.nameWithExactLength(5).forEach(System.out::println);

        System.out.println("\nProgram executed successfully.");
    }
}