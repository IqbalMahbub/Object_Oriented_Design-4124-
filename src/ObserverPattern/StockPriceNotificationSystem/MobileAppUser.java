package ObserverPattern.StockPriceNotificationSystem;

public class MobileAppUser extends ObseverStock{
    public MobileAppUser(Stock stock) {
        this.stock=stock;
        stock.attatch(this);
    }

    @Override
    public void update() {
        System.out.println("Mobile User Notified : AAPL price now "+ stock.getPrice());
    }
}
