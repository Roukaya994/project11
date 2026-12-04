import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Clavier", 45.99));
        products.add(new Product(1, "Souris", 19.99));
        products.add(new Product(2, "Écran", 199.99));

        ProductManagement pm = new ProductManagement();

        // 1. Affichage de tous les produits
        System.out.println("=== Tous les produits ===");
        pm.displayProducts(products, System.out::println);

        // 2. Filtrage : produits dont le prix > 50
        System.out.println("\n=== Produits avec prix > 50 ===");
        pm.displayProductsByFilter(products, p -> p.getPrix() > 50, System.out::println);

        // 3. Récupération des noms
        System.out.println("\n=== Noms des produits ===");
        String noms = pm.returnProductsNames(products, Product::getNom);
        System.out.println(noms);

        // 4. Création d'un produit via Supplier
        System.out.println("\n=== Création d'un produit ===");
        Product nouveau = pm.createProduct(() -> new Product(4, "Webcam", 59.99));
        System.out.println(nouveau);

        // 5. Tri par id
        System.out.println("\n=== Produits triés par id ===");
        List<Product> tries = pm.sortProductsById(products, Comparator.comparingInt(Product::getId));
        tries.forEach(System.out::println);

        // 6. Conversion en Stream
        System.out.println("\n=== Stream : produits avec prix < 100 ===");
        pm.convertToStream(products)
                .filter(p -> p.getPrix() < 100)
                .forEach(System.out::println);
    }
}