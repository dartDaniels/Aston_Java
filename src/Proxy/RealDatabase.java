package Proxy;

public class RealDatabase implements Database {
    @Override
    public boolean connect() {
        System.out.println("Подключение к базе данных");
        return true;
    }

    @Override
    public void disconnect() {
        System.out.println("Отключение от базы данных");
    }

}
