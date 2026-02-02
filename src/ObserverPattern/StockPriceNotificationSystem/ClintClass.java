package ObserverPattern.StockPriceNotificationSystem;

public class ClintClass {
    public static void main(String[] args) {
        Stock stock =new Stock();
        new MobileAppUser(stock);
        new EmailAlertUser(stock);
        new WebDashboardUser(stock);
        System.out.println("First stock price: AAPL -> 175.50");
        stock.setPrice(175.50);
        System.out.println();
        System.out.println();
        System.out.println("Updated stock price: AAPL -> 200.50");
        stock.setPrice(200.50);
    }
}
