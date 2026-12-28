public class practice_28 {
    public static void main(String[] args){
        int totalAmount=5000;
        int quantity=0;
        try{
            System.out.println("Order process started");
            try{
                int pricePerItem=totalAmount/quantity;
                System.out.println("Price per item is: "+pricePerItem);
            }
            catch(ArithmeticException e){
                System.out.println("Quantity cannot be zero");
            }
            System.out.println("Order details checked");
            int[] orderIds={101,102,103};
            System.out.println("Order ID is: "+orderIds[3]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Order ID not found");
        }
        System.out.println("Application completed");
    }
}