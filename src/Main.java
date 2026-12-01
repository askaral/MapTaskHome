import java.util.*;

public class Main {
    public static void main(String[] args) {

        String [] cars = {"BMW","Mercedes","Audi","BMW","Toyota","Audi","BMW","Mercedes","Ford"};
        System.out.println(carCounter(cars));
        Map<String, Double> products = new HashMap<>();
        products.put("Milk", 0.95);
        products.put("Meat", 4.99);
        products.put("Apple", 1.99);
        products.put("Bread", 0.55);
        System.out.println(products);
        addProduct( products, "Banana", 1.49);
        System.out.println(products);
        removeProduct(products, "Apple");
        System.out.println(products);
        minPriceProduct(products);
        Map<String,Integer> students = new LinkedHashMap<>();
        students.put("Askar", 25);
        students.put("Kymbat", 21);
        students.put("Asman", 18);
        students.put("Baysal", 19);
        getAge(students);
    }
    public static Map<String, Integer> carCounter(String [] cars){
        Map<String, Integer> carMap = new HashMap<>();
        for (String car : cars) {
            carMap.put(car, carMap.getOrDefault(car, 0) + 1);
        }
        return carMap;
    }
    public static void addProduct(Map<String,Double> products, String name, Double price){
        products.put(name, price);
    }
    public static void removeProduct(Map<String,Double> products, String name){
        products.remove(name);
    }
    public static void minPriceProduct(Map<String,Double> products){
        Double minPrice = Collections.min(products.values());
        for (String name : products.keySet()) {
            if (products.get(name) == minPrice){
                System.out.println(name + "=" + minPrice);
            }
        }
    }
    public static void getAge(Map<String,Integer> students){
        for (String s : students.keySet()) {
            if(students.get(s) >= 20){
                System.out.println(s + " "+ students.get(s));
            }

        }
    }

}