package Homework_problemsets.ProblemSet_08;
class Restaurant {
    double calculateTotalBill(double foodPrice) {
        return foodPrice + foodPrice * 0.10;
    }

    int estimateDeliveryTime() {
        return 40;
    }
}

class FastFoodRestaurant extends Restaurant {
    double calculateTotalBill(double foodPrice) {
        return foodPrice + foodPrice * 0.15;
    }

    int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {
    int estimateDeliveryTime() {
        return 60;
    }
}

public class food {
    public static void main(String[] args) {

        Restaurant r = new Restaurant();

        Restaurant f = new FastFoodRestaurant();

        Restaurant d = new FineDiningRestaurant();

        System.out.println("Normal bill: " + r.calculateTotalBill(500));
        System.out.println("Delivery: " + r.estimateDeliveryTime() + " mins");

        System.out.println("Fast food bill: " + f.calculateTotalBill(500));
        System.out.println("Delivery: " + f.estimateDeliveryTime() + " mins");

        System.out.println("Fine dining bill: " + d.calculateTotalBill(500));
        System.out.println("Delivery: " + d.estimateDeliveryTime() + " mins");
    }
}