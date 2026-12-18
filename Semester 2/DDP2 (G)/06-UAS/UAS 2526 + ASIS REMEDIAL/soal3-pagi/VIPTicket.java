public class VIPTicket extends Ticket {
    private double discountPercentage;
 
    public VIPTicket(String movieName, double basePrice, String seatNumber, double discountPercentage){
        super(movieName, basePrice, seatNumber);
        this.discountPercentage = discountPercentage;
    }
 
   public double getDiscount(){
   	return discountPercentage*getBasePrice();
   }
   
   @Override
   public double getFinalPrice(){
  	return getBasePrice()-getDiscount();
   }

   @Override
   public String ticketType() {
    return "VIP";
   }
}
