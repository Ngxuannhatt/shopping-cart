package murach.data;

import java.io.*;
import java.util.*;
import murach.business.Product;

public class ProductIO {

    public static Product getProduct(String productCode, String filepath) {
        if (productCode == null) return null;
        ArrayList<Product> products = getProducts(filepath);
        for (Product p : products) {
            if (productCode.equalsIgnoreCase(p.getCode())) {
                return p;
            }
        }
        return null;
    }

    public static ArrayList<Product> getProducts(String filepath) {
        ArrayList<Product> products = new ArrayList<>();
        File file = new File(filepath);
        if (!file.exists()) {
            return products;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() >= 3) {
                    String code = t.nextToken();
                    String description = t.nextToken();
                    double price = Double.parseDouble(t.nextToken());
                    products.add(new Product(code, description, price));
                }
                line = in.readLine();
            }
        } catch (IOException e) {
            System.err.println(e);
        }
        return products;
    }
}