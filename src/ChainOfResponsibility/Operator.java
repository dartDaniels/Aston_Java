package ChainOfResponsibility;

public class Operator extends SupportHandler {
    @Override
    protected boolean canHandle(int difficult) {
        if (difficult == 1) {
            System.out.println("Оператор обработал запрос, цепочка завершена");
            return true;
        }
        return false;
    }
}
