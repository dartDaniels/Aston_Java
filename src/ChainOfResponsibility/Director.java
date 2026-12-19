package ChainOfResponsibility;

public class Director extends SupportHandler {
    @Override
    protected boolean canHandle(int difficult) {
        if (difficult == 3) {
            System.out.println("Директор обработал запрос, цепочка завершена");
            return true;
        }
        return false;
    }
}
