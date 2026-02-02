package ObserverPattern.StockPriceNotificationSystem;

public class EmailAlertUser extends ObseverStock{
    public EmailAlertUser(Stock stock) {
        this.stock=stock;
        stock.attatch(this);
    }

    @Override
    public void update() {
        System.out.println("EmailAlert User Notified : AAPL price now "+ stock.getPrice());
    }
}
