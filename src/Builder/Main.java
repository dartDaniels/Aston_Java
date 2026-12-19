package Builder;

public class Main {
    public static void main(String[] args) {
         Pizza mozarella = new Pizza.Builder()
                .addCheese()
                .addMushrooms()
                .build();

        System.out.println(mozarella.toString());

        Pizza margarita = new Pizza.Builder()
                .addCheese()
                .addSauce()
                .build();

        System.out.println(margarita.toString());
    }
}
