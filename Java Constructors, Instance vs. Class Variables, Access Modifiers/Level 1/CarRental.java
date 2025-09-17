class CarRental {
    String customerName;
    String carModel;
    int rentalDays;
    double costPerDay = 1000.0;

    CarRental(String customerName, String carModel, int rentalDays) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
    }

    public void calculateCost() {
        double total = rentalDays * costPerDay;
        System.out.println("Customer: " + customerName + ", Car: " + carModel + ", Total Cost: " + total);
    }

    public static void main(String[] args) {
        CarRental cr = new CarRental("Charlie", "SUV", 5);
        cr.calculateCost();
    }
}