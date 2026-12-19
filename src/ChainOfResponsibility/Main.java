package ChainOfResponsibility;

public class Main {
    public static void main(String[] args) {
        int difficult = 2;

        Operator operator = new Operator();
        Engineer engineer = new Engineer();
        Director director = new Director();

        operator.setNext(engineer).setNext(director);
        operator.handle(difficult);
    }
}
