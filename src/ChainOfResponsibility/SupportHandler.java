package ChainOfResponsibility;

public abstract class SupportHandler {
    private SupportHandler nextHandler;

    protected void handle(int difficult) {
        if (canHandle(difficult)) {
            System.out.println("Цикл завершен");
        } else if (nextHandler != null) {
            nextHandler.handle(difficult);
        } else {
            System.out.println("Никто не смог обработать запрос");
        }
    }

    public SupportHandler setNext(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    protected abstract boolean canHandle(int difficult);
}
