public class Cinema {
    public static void main(String[] args){
        Ticket[] cart=new Ticket[3];
        cart[0]=new RegularTicket("Joker", 50000, "E-8", 5000);
        cart[1]=new RegularTicket("Joker", 50000, "F-8", 5000);
        cart[2]=new VIPTicket("Joker", 100000, "D-5", 0.1);

        for (int i = 0; i < cart.length; i++) {
            if (cart[i] instanceof VIPTicket) {
                VIPTicket vip = (VIPTicket) cart[i];
                System.out.println("movie: " + cart[i].getMovieName() + ", ticket type: " + cart[i].ticketType() + ", discount: " + vip.getDiscount() + ", final price: " + cart[i].getFinalPrice());
            } else {
                System.out.println("movie: " + cart[i].getMovieName() + ", ticket type: " + cart[i].ticketType() + ", seat: " + cart[i].seatNumber() + ", final price: " + cart[i].getFinalPrice());
            }
        }

        System.out.println("Total price: "+computeTotalPrice(cart));
    }
 
	/* 3c: implement this method */
    public static double computeTotalPrice(Ticket[] tickets){
        double totalPrice = 0;

        for (int i = 0; i < tickets.length; i++) {
            totalPrice += tickets[i].getFinalPrice();
        }

        return totalPrice;
    }
}
