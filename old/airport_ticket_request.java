public class AirlineTicketProcessor{
    public static void main(String[] args){
        int choice = 1;
        int ticketsRequested = 4;

        //Destination SEAT TRACKING
        int lagosSeats = 10;
        int abujaSeats = 5;
        int kanoSeats = 2;

        //REVENUE TRACKING
        double totalRevenue = 0.0;

        //STEP 1: MENU LOOP
        do{
            System.out.println("----AIRLINE TICKET MENU----");
            System.out.println("1) LAGOS");
            System.out.println("2) ABUJA");
            System.out.println("3) KANO");
            System.out.println("4) Exit");
            System.out.println("--------------------------");

            if (choice == 4 ){
                System.out.println("Exiting Menu. . .");
                break;

            if (ticketsRequested <=0){
                System.out.println("Error: Ticket order must me atleast 1.");
                choice = 4;
                continue;
            }
            String destinationName = "";
            double baseFare = 0.0;
            int avaliableSeats = 0;

            //STEP 2: DESTINATION SELECTION
            switch (choice) {
            	case 1:
            		destinationName = "LAGOS";
                    baseFare = 120000;
                    avaliableSeats = lagosSeats;
            		break;
                case 2:
                    destinationName = "ABUJA";
                    baseFare = 125000;
                    avaliableSeats = abujaSeats;
                    break;
                case 3:
                    destinationName = "KANO";
                    baseFare = 110000;
                    avaliableSeats = kanoSeats;
                    break;
            	default:
                    System.out.println("Error: Invalid Destination Choice.");
                    choice = 4;
            		break;
            }
            System.out.println("\n Requested Tickets: " + ticketsRequested);

            //Seats AVALIABILITY
            if (avaliableSeats == 0){
                System.out.println("No Flights avaliable for this destination.");
            } else if (ticketsRequested > avaliableSeats){
                System.out.println("Requested Seats is unavaliable. Only " + avaliableSeats + " seat(s) left.");
            } else{
                double totalPrice = ticketsRequested * baseFare;

                if (ticketsRequested >= 4){
                    totalPrice *= 0.90;
                    System.out.println("Congratulation! You qualified for 10% group discount");
                }

                //Confirm booking and update tracking variables.
                System.out.println("Booking Confirmed for " + destinationName + "!");
                System.out.println("Total Price: ");
            }
            }
        } while (choice != 4);
    }
}
