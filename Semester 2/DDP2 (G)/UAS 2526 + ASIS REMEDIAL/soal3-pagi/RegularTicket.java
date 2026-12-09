public class RegularTicket extends Ticket {
    private double serviceFee;
 
    public RegularTicket(String movieName, double basePrice, String seatNumber, double serviceFee){
        super(movieName, basePrice, seatNumber);
        this.serviceFee=serviceFee;
    }
 
    public double getServiceFee(){
        return serviceFee;
    }

    public boolean isNiceSeat() {
        String[] pisah = seatNumber().split("-");

        if ((pisah[0].equals("A") ||
             pisah[0].equals("B") ||
             pisah[0].equals("C") ||
             pisah[0].equals("D") ||
             pisah[0].equals("E")) && (
             pisah[1].equals("5") ||
             pisah[1].equals("6") ||
             pisah[1].equals("7") ||
             pisah[1].equals("8") ||
             pisah[1].equals("9") ||
             pisah[1].equals("10")
            )) {
                return true;
            }

        return false;
    }
 
    @Override
    /* 3b: implement this method */
    public double getFinalPrice(){       
        if (isNiceSeat()) {
            return getBasePrice() + getServiceFee() + getBasePrice()*0.10;
        }

        return getBasePrice() + getServiceFee();
    }

    @Override
    public String ticketType() {
        return "regular";
    }
}
