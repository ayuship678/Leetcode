class Cashier {

    private int custCount = 1;
    private int discountCust = 0;
    private double discount = 0.0;
    private int[] productPriceMap = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discountCust = n;
        this.discount = (100 - (double)discount)/100;
        for (int idx = 0; idx < products.length; idx++) {
            productPriceMap[products[idx]] = prices[idx];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0.0;
        for (int idx = 0; idx < product.length; idx++) {
            bill = bill + (amount[idx] * productPriceMap[product[idx]]);
        }
        if (custCount == discountCust) {
            custCount = 0;
            bill = bill * discount;
        }
        custCount++;
        return bill;
    }
}
