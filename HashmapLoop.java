import java.util.HashMap;

public class HashmapLoop {
    public static void main(String[] args) {
        
        HashMap<String,String> brands = new HashMap<String,String>();
        brands.put("Toyota", "Corolla");
        brands.put("Toyota", "Camry");
        brands.put("Toyota", "Lexus");
        brands.put("Hyundai", "I10");
        brands.put("Hyundai", "Santafe");

        brands.forEach((key,val)->{
            System.out.println("Key -> "+key+" Val "+ val);
        });
    }

  
}
