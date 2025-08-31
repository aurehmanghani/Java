import java.util.ArrayList;

public class ArrayListLoop {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Farari");
        cars.add("Limbergini");
        cars.add("Toyota Corolla");

        //cars.remove(0);
        cars.set(2,"test");
        for (String car: cars){
            System.out.println(car);
        }
    }
}
