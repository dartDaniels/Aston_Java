package ChainOfResponsibility;

public class Engineer extends SupportHandler {
    @Override
    protected boolean canHandle(int difficult) {
        if (difficult == 2) {
            System.out.println("Инженер обработал запрос, цепочка завершена");
            return true;
        }
        return false;
    }
}
