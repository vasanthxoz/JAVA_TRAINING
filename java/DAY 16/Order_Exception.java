public class Order_Exception {
    public static void main(String[] args) {
        int totalamount = 5000;
        int quantity = 0;
        try{
            System.out.println("Order process started");
            try{
                int priceperitem = totalamount/quantity;
                System.out.println("Price for item: "+priceperitem);
            }
            catch(ArithmeticException e){
                System.out.println("Error: Quantity cannot be zero");
            }
            System.out.println("Order details checked");
            int[] orderIds ={101,102,103};
            System.out.println("OrderId: "+orderIds[5]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Error: unable to proces  the order");
        }
        System.out.println("Application completed");
    }
}
