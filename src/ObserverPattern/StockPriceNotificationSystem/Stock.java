package ObserverPattern.StockPriceNotificationSystem;

import java.util.ArrayList;
import java.util.List;

public class Stock {
    List<ObseverStock> obseverStockList =new ArrayList<ObseverStock>();
    String symbol;
    double price;
    public void setPrice(double price){
        this.price=price;
        notifyALlObserverStock();
    }
    public double getPrice(){
        return price;
    }
    public void attatch(ObseverStock obseverStock){
        obseverStockList.add(obseverStock);
    }

    private void notifyALlObserverStock() {
        for (ObseverStock obseverStock: obseverStockList){
            obseverStock.update();
        }
    }
}
