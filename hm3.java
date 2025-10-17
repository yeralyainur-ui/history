class Order implements Cloneable {
    String mainDish;
    String drink;
    String dessert;
    String deliveryMethod;

    public String getMainDish() {
        return mainDish;
    }

    public String getDrink() {
        return drink;
    }

    public String getDessert() {
        return dessert;
    }

    public String getDeliveryMethod() {
        return deliveryMethod;
    }

    @Override
    public Order clone() {
        try {
            return (Order) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void showOrder() {
        System.out.println("Order Summary:");
        System.out.println("Main Dish: " + mainDish);
        System.out.println("Drink: " + drink);
        System.out.println("Dessert: " + dessert);
        System.out.println("Delivery Method: " + deliveryMethod);
    }

    public void setDrink(String water) {
    }
}

class OrderBuilder {
    private String mainDish;
    private String drink;
    private String dessert;
    private String deliveryMethod;

    public OrderBuilder setMainDish(String mainDish) {
        this.mainDish = mainDish;
        return this;
    }

    public OrderBuilder setDrink(String drink) {
        this.drink = drink;
        return this;
    }

    public OrderBuilder setDessert(String dessert) {
        this.dessert = dessert;
        return this;
    }

    public OrderBuilder setDeliveryMethod(String deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
        return this;
    }

    public Order build() {
        Order order = new Order();
        order.mainDish = this.mainDish;
        order.drink = this.drink;
        order.dessert = this.dessert;
        order.deliveryMethod = this.deliveryMethod;
        return order;
    }
}

class OrderManager {
    private static OrderManager instance;

    private OrderManager() {}

    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    public void logOrder(Order order) {
        System.out.println("Logging order: " + order.getMainDish() + " with " + order.getDrink());
    }
}
public class hm3 {
    public static void main(String[] args) {

        Order order1 = new OrderBuilder()
                .setMainDish("burger")
                .setDrink("Cola")
                .setDessert("Cake")
                .setDeliveryMethod("Express")
                .build();

        OrderManager.getInstance().logOrder(order1);
        order1.showOrder();
        Order clonedOrder = order1.clone();
        clonedOrder.setDrink("Water");
        clonedOrder.showOrder();

        Order order2 = new OrderBuilder()
                .setMainDish("Burger")
                .setDrink("Water")
                .setDessert("Ice Cream")
                .setDeliveryMethod("Standard")
                .build();
        OrderManager.getInstance().logOrder(order2);

        order2.showOrder();
    }
}























