public class TestDelivery {
    public static void main(String[] args) {
        double weight = 10.0;

        Deliverable express = new ExpressDelivery("FastShip");
        Deliverable economy = new EconomyDelivery("CheapShip");

        System.out.println("น้ำหนักสินค้า: " + weight + " กก.");
        System.out.println("ค่าขนส่งแบบ Express: " + express.calculateShippingCost(weight));
        System.out.println("ค่าขนส่งแบบ Economy: " + economy.calculateShippingCost(weight));
    }
}
