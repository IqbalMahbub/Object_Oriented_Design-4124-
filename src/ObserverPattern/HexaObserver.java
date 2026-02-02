package ObserverPattern;

public class HexaObserver extends Observer{
    public  HexaObserver(Subject subject){
        this.subject = subject;
        subject.attatch(this);
    }

    @Override
    public void update() {
        System.out.println("Octal String: "+Integer.toHexString(subject.getState()));
    }
}
