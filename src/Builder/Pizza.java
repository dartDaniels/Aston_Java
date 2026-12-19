package Builder;

public class Pizza {
    private boolean cheese;
    private boolean sauce;
    private boolean mushrooms;

    private Pizza(boolean cheese, boolean sauce, boolean mushrooms) {
        this.cheese = cheese;
        this.sauce = sauce;
        this.mushrooms = mushrooms;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "cheese=" + cheese +
                ", sauce=" + sauce +
                ", mushrooms=" + mushrooms +
                '}';
    }

    public static class Builder {
        private boolean cheese;
        private boolean sauce;
        private boolean mushrooms;

        public Builder addCheese() {
            cheese = true;
            return this;
        }
        public Builder addSauce() {
            sauce = true;
            return this;
        }
        public Builder addMushrooms() {
            mushrooms = true;
            return this;
        }

        public Pizza build() {
            return new Pizza(cheese, sauce, mushrooms);
        }
    }
}
