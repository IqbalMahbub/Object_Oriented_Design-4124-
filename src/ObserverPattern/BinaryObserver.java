package ObserverPattern;

public class BinaryObserver extends Observer{
    public BinaryObserver(Subject subject){
        this.subject=subject;
        subject.attatch(this);
    }
    @Override
    public void update() {
        System.out.println("Binary value: "+Integer.toBinaryString(subject.getState()));
    }
}
