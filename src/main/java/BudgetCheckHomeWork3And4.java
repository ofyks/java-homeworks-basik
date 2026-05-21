public class BudgetCheckHomeWork3And4 {

    public static void main(String[] args) {
        double[] prices = {199.99, 300.0, 4000.50, 500.0, 150.35};

        double budget = 70000.0;
        double total = 0;

        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }
        System.out.println("Общая сумма товаров: " + total);


        if (budget >= total) {
            System.out.println("Бюджета хватает");
            System.out.println("Остаток: " + (budget - total));
        } else {
            System.out.println("Бюджета не хватает:");
            System.out.println("Не хватает: " + (total - budget));
        }

        double howMuchSpend = 0;
        int howMuchBuy = 0;

        for (int i = 0; i < prices.length; i++) {
            double currentPrice = prices[i];

            if (howMuchSpend + currentPrice <= budget ) {
                howMuchSpend += currentPrice;
                howMuchBuy++;
            }
            else {
                break;
            }
        }
        System.out.println("Куплено: " + howMuchBuy + " товара(ов) на сумму " + howMuchSpend);
        System.out.println("Остаток бюджета: " + (budget - howMuchSpend));
        System.out.println("Не куплено: " + (prices.length - howMuchBuy) + " товара(ов)");

    }
}
