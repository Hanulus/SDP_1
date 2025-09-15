public class Pizza {
    private final String dough;
    private final String sauce;
    private final String topping;
    private final String size;
    private final boolean cheese;

    private Pizza(Builder builder) {
        this.dough = builder.dough;
        this.sauce = builder.sauce;
        this.topping = builder.topping;
        this.size = builder.size;
        this.cheese = builder.cheese;
    }

    public String toString() {
        return "Pizza {" +
                "dough='" + dough + '\'' +
                ", sauce='" + sauce + '\'' +
                ", topping='" + topping + '\'' +
                ", size='" + size + '\'' +
                ", cheese=" + cheese +
                '}';
    }

    public static class Builder {
        private String dough;
        private String sauce;
        private String topping;
        private String size;
        private boolean cheese;

        public Builder setDough(String dough) {
            this.dough = dough;
            return this;
        }

        public Builder setSauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public Builder setTopping(String topping) {
            this.topping = topping;
            return this;
        }

        public Builder setSize(String size) {
            this.size = size;
            return this;
        }

        public Builder setCheese(boolean cheese) {
            this.cheese = cheese;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}

class Main {
    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder()
                .setDough("Thin crust")
                .setSauce("Tomato basil")
                .setTopping("Pepperoni")
                .setSize("Large")
                .setCheese(true)
                .build();

        System.out.println(pizza);
    }
}
