/*
Name      : Abdullah Mohammed Alamri
Section   : CS5
Studint ID: 2335287
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class BookingSystem {
    final static int MAX_Ticket = 100;
    static PrintWriter fWrite ;
    
    public static void main(String[] args) throws FileNotFoundException{
        
        // Input file paths
        File inputFile = new File("C:\\Users\\moshr\\OneDrive\\Desktop\\flight_passenger.txt");
        File inputCommands = new File("C:\\Users\\moshr\\OneDrive\\Desktop\\inputCommands.txt");
        File output = new File("C:\\Users\\moshr\\OneDrive\\Desktop\\output.txt");
        
        //file exist cheker
        if(!inputFile.exists()){
            System.out.println("flight_passenger File is not exist");
            System.exit(0);
        }
        //file exist cheker
        if(!inputCommands.exists()){
            System.out.println("InputCommands File is not exist");
            System.exit(0);
        }
        //file exist cheker
        if(!output.exists()){
            System.out.println("Output File is not exist");
            System.exit(0);
        }
        
        // Initialize PrintWriter for writing to output file
        fWrite = new PrintWriter(output);
        
        // Scanner for reading input from files
        Scanner input = new Scanner(inputFile);
        
        // Arrays to store flights and passengers
        Flight[] flight = new Flight[input.nextInt()];
        Passenger[] passenger = new Passenger[input.nextInt()];
        
        String command = null;
        
        // Read data from flight_passenger.txt file
        int flightInd=0,passInd=0;
        
        while(input.hasNext()){
            command = input.next();
            
            // Command: AddFlight
            if(command.equalsIgnoreCase("AddFlight")){
                flight[flightInd] = new Flight(input.next(),input.next(),input.next(),input.nextInt(),input.nextInt(),input.nextInt());
                fWrite.println("Flight "+flight[flightInd].getFlightNumber()+" added succsessfully");
                
                flightInd++;
            }
            
            // Command: AddPassenger
            else if(command.equalsIgnoreCase("AddPassenger")){
                passenger[passInd] = new Passenger(input.next(),input.next());
                fWrite.println( "Passenger "+passenger[passInd].getName()+" added successfully");
                
                passInd++;
            }
        }
        input.close();
        
        // Scanner for reading commands from inputCommands.txt file
        Scanner inputC = new Scanner(inputCommands);
        
        // Array to store tickets
        Ticket[] tickets = new Ticket[MAX_Ticket];
        int tindex = 0;
        
        // Read commands from inputCommands.txt file
        while(inputC.hasNext()){
            command = inputC.next();
            
            if (command.equalsIgnoreCase("BookTicket")){
            // Check if tindex is within the bounds of the tickets array
                if(tindex < MAX_Ticket) {
                    if(bookTicket(tickets, tindex, passenger, inputC.next(), flight, inputC.next(), inputC.nextInt(), inputC.next(), inputC.next())){
                    tindex++; 
                        
                    }
                    
                }
            // Command: GenerateInvoice    
            }else if(command.equalsIgnoreCase("GenerateInvoice")){

                int Res = inputC.nextInt();
                GenerateInvoice(tickets, tindex, Res);

            // Command: GenerateFlightInvoice
            }else if(command.equalsIgnoreCase("GenerateIFlightnvoice")){
                GenerateFlightInvoice(tickets,tindex,flight, inputC.next());
            }
        }
        
        inputC.close();
        
        fWrite.flush(); // immediately save in the file
        fWrite.close(); // closing tile write object
        
    }
//------------------------------------------------------------------------------    
    // Method to generate invoice for a specific flight
    public static void GenerateFlightInvoice(Ticket[] tickets,int tindex,Flight[] flight, String flightnumber){
        int fIndex = SearchFlight(flight, flightnumber);
        double finalPrice = 0;
        
        if(fIndex != -1){
            
            fWrite.println("\n*********************Generate Flight Invoice**************************\n");
            fWrite.println("Seat Plane for flight "+flightnumber+" is: \n************************************");
            fWrite.println(flight[fIndex].printSeatPlan());
            
            for(int i = 0; i<tindex;i++){    
                if(flight[fIndex].getFlightNumber().equals(tickets[i].getFlight())){    
                
                    fWrite.println(tickets[i].toString());
                    finalPrice += tickets[i].ticketPrice();
            }
        }
            fWrite.println("\nTotal Invoice price ="+finalPrice);
        
        }else{
            
            fWrite.println("\n*********************Generate Flight Invoice**************************\n");
            fWrite.println("Flight Not Found or No Ticket booked for this flight");
            
        }
    }
//------------------------------------------------------------------------------
    // Method to generate invoice for a specific ticket reservation number
    public static void GenerateInvoice(Ticket[] tickets,int tindex,int Res){
        
        int index = SearchTicket(tickets ,tindex, Res);
        
        if(index != -1){
            
            fWrite.println("\n*********************Generate Ticket Invoice**************************\n");
            fWrite.println("Seat booked successfully");
            fWrite.println(tickets[index].toString());
            fWrite.println("Total ticket price = "+ tickets[index].ticketPrice());

        }else{
            fWrite.println("\n*********************Generate Ticket Invoice**************************\n");
            fWrite.println("Reservation Number is not available");

        }
         
    }
//------------------------------------------------------------------------------
    // Method to search for a ticket using reservation number
    public static int SearchTicket(Ticket[] tickets, int tindex, int Res){

        for(int i=0;i<tindex;i++){
            if(tickets[i] != null && tickets[i].getReservationConfirmationNumber() == Res){

                return i;
            }
        }
        return -1;
    }
//------------------------------------------------------------------------------
    // Method to book a ticket
    public static boolean bookTicket(Ticket[] tickets, int tindex, Passenger[] passenger,String passPort, Flight[] flight, String flightNumber,int seatRow,String seatcol, String classType){
        int pIndex = SearchPassenger(passenger, passPort);
        int fIndex = SearchFlight(flight, flightNumber);
        
        if(pIndex == -1){
            
            fWrite.println("\n*********************BookTicket**************************\n");
            fWrite.println("Passenger with passport number " +passPort+" Not Registered");
            
            return false;
        }
        if(fIndex == -1){
            
            fWrite.println("\n*********************BookTicket**************************\n");
            fWrite.println("Flight " +flightNumber+" Not Found");
            
            return false;
        }
        if(flight[fIndex].isSeatAvailable(seatRow, seatcol.charAt(0))){
            tickets[tindex] = new Ticket(passenger[pIndex], flight[fIndex], seatcol, seatRow, classType);
                    
            Ticket.reservationNumber++;
            
            flight[fIndex].bookSeat(seatRow, seatcol.charAt(0), passenger[pIndex].getPassportNumber());
            fWrite.println("\n*********************BookTicket**************************\n");
            fWrite.println("Seat booked successfully");
            fWrite.println(tickets[tindex].toString());
                    
        }else{
            
            fWrite.println("\n*********************BookTicket**************************\n");
            fWrite.print("Seat " +seatRow+seatcol+" already Reserved Or Not found\n");
            
            return false;
        }
        return true;
    }
//------------------------------------------------------------------------------    
    // Method to search for a passenger using passport number
    public static int SearchPassenger(Passenger[] Passenger,String passPort){
        
        for(int i = 0; i < Passenger.length; i++){
            if(Passenger[i].getPassportNumber().equals(passPort)){
                return i;
            }
        }
        return -1;
    }
//------------------------------------------------------------------------------    
    // Method to search for a flight using flight number
    public static int SearchFlight(Flight[] flight,String flightNumber){
        for(int i = 0; i < flight.length; i++){
            
            if(flight[i].getFlightNumber().equals(flightNumber)){
                return i;  
            }
        }
        return -1;
    }
}
