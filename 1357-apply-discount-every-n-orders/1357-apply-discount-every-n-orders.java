class Cashier {
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> prodPriceMap;
    private int totalCustomer = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        this.prodPriceMap = new HashMap<>();
        for(int i=0; i<products.length; i++) {
            prodPriceMap.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        totalCustomer++;
        boolean isDiscountNeeded = totalCustomer % n == 0;

        long bill = 0;

        for(int i=0; i<product.length; i++) {
            bill += (long) prodPriceMap.get(product[i]) * amount[i];
        }

        if(isDiscountNeeded) {
            return bill * ((100.0 - discount) / 100.0);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */