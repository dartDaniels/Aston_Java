package Proxy;

public class ProxyDatabase implements Database {
    private final RealDatabase database;
    private final boolean VPNIsOn = true;

    public ProxyDatabase(RealDatabase database) {
        this.database = database;
    }

    @Override
    public boolean connect() {
        System.out.println("Проверка прав доступа");
        if (VPNIsOn) {
            if (database.connect()) {
                System.out.println("Подключение успешно");
                return true;
            }
        }
        return false;
    }

    @Override
    public void disconnect() {
        database.disconnect();
        System.out.println("Подключение разорвано");

    }
}
