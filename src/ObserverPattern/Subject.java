package ObserverPattern;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private List<Observer> observers = new ArrayList<Observer>();
    int state;
    public int getState(){
        return state;
    }
    public void setState(int state){
        this.state=state;
        notifytoAllObserver();
    }
    public void attatch(Observer observer){
        observers.add(observer);
    }

    private void notifytoAllObserver() {
        for (Observer observer:observers){
            observer.update();
        }
    }
}

