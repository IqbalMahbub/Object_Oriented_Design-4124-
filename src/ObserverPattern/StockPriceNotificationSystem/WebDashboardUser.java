package ObserverPattern.StockPriceNotificationSystem;

public class WebDashboardUser extends ObseverStock{
    public WebDashboardUser(Stock stock) {
        this.stock=stock;
        stock.attatch(this);
    }

    @Override
    public void update() {
        System.out.println("Web Dashboard User Notified : AAPL price now "+ stock.getPrice());
    }
}
