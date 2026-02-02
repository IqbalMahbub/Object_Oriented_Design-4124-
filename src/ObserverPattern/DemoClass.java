package ObserverPattern;

public class DemoClass {
    public static void main(String[] args) {
        Subject subject =new Subject();
        new BinaryObserver(subject);
        new HexaObserver(subject);
        new OctalObserver(subject);

        System.out.println("First Integer Value: 15");
        subject.setState(15);
        System.out.println("Updated integer valur :20");
        subject.setState(20);
    }

}
