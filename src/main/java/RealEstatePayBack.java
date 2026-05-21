import java.util.Scanner;

public class RealEstatePayBack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите стоимость недвижимости: ");
        float propertyPrice = sc.nextFloat();

        System.out.print("Введите аренду за месяц: ");
        float monthleRent = sc.nextFloat();

        System.out.print("Введите годовую индексацию (%): ");
        float yearlyIndexation = sc.nextFloat();

        float totalEarned = 0;
        int month = 0;

        while (totalEarned < propertyPrice) {
            month++;
            totalEarned = totalEarned + monthleRent;

            if (month % 12 == 0) {
                monthleRent += monthleRent * (yearlyIndexation / 100);
            }
        }

        System.out.println("Заработали: " + totalEarned + "рублей за " + month + " месяцев");
    }
}
