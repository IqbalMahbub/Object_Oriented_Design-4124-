package ObserverPattern;

public class OctalObserver extends Observer{

    public  OctalObserver(Subject subject){
        this.subject = subject;
        subject.attatch(this);
    }

    @Override
    public void update() {
        System.out.println("Octal String: "+Integer.toOctalString(subject.getState()));
    }
}
