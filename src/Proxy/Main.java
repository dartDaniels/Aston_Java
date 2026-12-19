package Proxy;

public class Main {
    public static void main(String[] args) {
        RealDatabase database = new RealDatabase();
        Database proxyDatabase = new ProxyDatabase(database);

        proxyDatabase.connect();
        proxyDatabase.disconnect();
    }
}
