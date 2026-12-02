public abstract class Counter implements Runnable {

    private String name;
    private String[] items;
    private DaySales sales;

    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;

    public Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    public abstract int extraCharge();

    public void run() {

        for (String item : items) {

            try {
                int price = Menu.price(item) + extraCharge();

                Thread.(50);

                int billNo = sales.issueBill(price);

                bills++;
                amount = amount + price;

                System.out.println(
                    String.format("B%d", billNo)
                    + " " + name
                    + " " + item
                    + " Rs. " + price
                );

            } catch (ItemUnavailableException e) {



            } catch (InterruptedException e) {

    
            }
        }
    }

    public getName() {
        return name;
    }

    public getBills() {
        return bills;
    }

    public getRejected() {
        return rejected;
    }

    public getAmount() {
        return amount;
    }
}