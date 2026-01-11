package app;

public class Main {
    public static void main(String[] args){
        int orderNo;
        String product;
        double price;
        double total;
        int days;
        int quantity;
        double avgPerDay;

        orderNo = 1;
        product = "smartphone";
        price = 305.99;
        days = 5;
        quantity = 30;
        total = quantity*price;
        avgPerDay = total/days;

        System.out.printf("Product No %d: %s,%n" , orderNo, product);
        System.out.printf("total sales for %d days is EUR %.2f,%n", days, total);
        System.out.printf("sales by day is EUR %.2f.%n",avgPerDay);

        orderNo = 2;
        product = "laptop";
        price = 570.95;
        days = 7;
        quantity = 10;
        total = quantity*price;
        avgPerDay = total/days;

        System.out.printf("Product No %d: %s,%n" , orderNo, product);
        System.out.printf("total sales for %d days is EUR %.2f,%n", days, total);
        System.out.printf("sales by day is EUR %.2f.%n",avgPerDay);
    }
}
