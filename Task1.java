import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {

        ArrayList<Integer> speeds = new ArrayList<Integer>(10); // объявите список
        speeds.add(120);
        speeds.add(75);
        speeds.add(42);
        speeds.add(60);
        speeds.add(110);
        speeds.add(20);

        int sum = 0;
        for (int i = 0;i < speeds.size(); i++) {
            sum = sum + speeds.get(i);  // сложите все значения в списке
        }

        int averageSpeed = sum / speeds.size(); // вычислите среднюю скорость
        System.out.println("Средняя скорость равна " + averageSpeed + " км/ч");
    }
}