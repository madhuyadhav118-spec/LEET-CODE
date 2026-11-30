class Cashier {
    int n;
    int c;
    int discount;
    HashMap<Integer,Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i = 0 ; i < prices.length; i++) {
            map.put(products[i],prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        double sum = 0;
        c++;
        for(int i  = 0 ; i < product.length; i++) {
            sum += map.get(product[i])*amount[i];
        }
        if(c % n == 0) {
            return sum * (double)(100-discount)/100;
        }
        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */