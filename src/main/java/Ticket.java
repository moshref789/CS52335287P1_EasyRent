/*
Name      : Abdullah Mohammed Alamri
Section   : CS5
Studint ID: 2335287
*/
public class Ticket {
    private Flight flight;
    private Passenger passenger;
    private int seatRow;
    private String seatNumber;
    private String classType;
    private int reservationConfirmationNumber = 100;
    static int reservationNumber = 0;
    
    public Ticket(Passenger passenger,Flight flight , String seatNumber, int row, String classType) {
        this.flight = flight;
        this.passenger = passenger;
        seatRow = row;
        this.seatNumber = seatNumber;
        this.classType = classType;
        
        this.reservationConfirmationNumber = reservationConfirmationNumber + reservationNumber;
        
    }
//------------------------------------------------------------------------------
    // getters
    
    public String getFlight() {
        return flight.getFlightNumber();
    }
//------------------------------------------------------------------------------    
    public Passenger getPassenger() {
        return passenger;
    }
//------------------------------------------------------------------------------
    public String getSeatNumber() {
        return seatNumber;
    }
//------------------------------------------------------------------------------
    public int getSeatRow() {
        return seatRow;
    }
//------------------------------------------------------------------------------    
    public String getClassType() {
        return classType;
    }
//------------------------------------------------------------------------------    
    public int getReservationConfirmationNumber() {
        return reservationConfirmationNumber;
    }
//------------------------------------------------------------------------------     
    // setters
    
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
//------------------------------------------------------------------------------    
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
//------------------------------------------------------------------------------    
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }
//------------------------------------------------------------------------------    
    public void setSeatRow(int seatRow) {
        this.seatRow = seatRow;
    }
//------------------------------------------------------------------------------    
    public void setClassType(String classType) {
        this.classType = classType;
    }
//------------------------------------------------------------------------------    
    // Calculate and return the ticket price based on the class type
    
    public double ticketPrice() {
        double tPrice = 2000;

        if(flight.getArrivalCity().equals("JED")){
            tPrice -= (tPrice * 0.2);
        }
        if(classType.equalsIgnoreCase("BusinessClass")){
            tPrice += (tPrice * 2);
            
        }else if(classType.equalsIgnoreCase("FirstClass")){
            tPrice += (tPrice * 4);
        }

        return tPrice += (tPrice*0.15);
    }
//------------------------------------------------------------------------------
    //display values 
    
    @Override
    public String toString() {
        return "Ticket information: \n" + "Reservation Confirmation Number= " + reservationConfirmationNumber + ", Flight Number= " +flight.getFlightNumber()+ ", Passenger Name= " + passenger.getName() + ", Seat Number= " +seatRow+""+seatNumber + ", Class Type= " + classType;
    }
//------------------------------------------------------------------------------
}
