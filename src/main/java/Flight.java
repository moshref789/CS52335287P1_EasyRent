/*
Name      : Abdullah Mohammed Alamri
Section   : CS5
Studint ID: 2335287
*/
public class Flight {
    
    private String flightNumber;
    private String departureCity;
    private String arrivalCity;
    private String[][] seatMap;
    private int gateNumber;
    private int row;
    private int colum;
    
    public Flight(String flightNumber, String departureCity, String arrivalCity, int gateNumber, int r, int c){
        
        seatMap = new String[r][c];
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.gateNumber = gateNumber;
        this.row = r;
        this.colum = c;
    }
//------------------------------------------------------------------------------
    // getters
    
    public String getFlightNumber() {
        return flightNumber;
    }
//------------------------------------------------------------------------------
    public String getDepartureCity() {
        return departureCity;
    }
//------------------------------------------------------------------------------
    public String getArrivalCity() {
        return arrivalCity;
    }
//------------------------------------------------------------------------------
    public String[][] getSeatMap() {
        return seatMap;
    }
//------------------------------------------------------------------------------
    public int getGateNumber() {
        return gateNumber;
    }
//------------------------------------------------------------------------------
    // setters
    
    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
//------------------------------------------------------------------------------
    public void setDepartureCity(String departureCity) {
        this.departureCity = departureCity;
    }
//------------------------------------------------------------------------------
    public void setArrivalCity(String arrivalCity) {
        this.arrivalCity = arrivalCity;
    }
//------------------------------------------------------------------------------
    public void setSeatMap(String[][] seatMap) {
        this.seatMap = seatMap;
    }
//------------------------------------------------------------------------------
    public void setGateNumber(int gateNumber) {
        this.gateNumber = gateNumber;
    }
//------------------------------------------------------------------------------   
    
    // add passenger ID to the flight set map
    public boolean bookSeat(int row , char colum ,String passengerID){
        // convert char to int
        int c =  -1*('A'- colum);
        
        seatMap[row - 1][c] = passengerID + "\t";
        return true;
    }
//------------------------------------------------------------------------------    
    // Chack if the seat is available
    public boolean isSeatAvailable(int row ,char colum){
        // convert char to int
        int c=  -1*('A'- colum);
        
        return row >= 0 && row < seatMap.length && c >= 0 && c < seatMap[0].length && seatMap[row][c] == null;
    }
//------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "flightNumber=" + flightNumber +", departureCity=" + departureCity +", arrivalCity= " + arrivalCity + ", gateNumber=" + gateNumber + ", row =" + row + ", column =" +colum ;
    }
//------------------------------------------------------------------------------    
    // method to generate the seat map and store it in a string to return it
    public String printSeatPlan() {
        for (int i = 0; i < seatMap.length; i++) {
        for (int j = 0; j < seatMap[i].length; j++) {
            if (seatMap[i][j] == null) {
                seatMap[i][j] = "O\t";
            }
        }
    }
        int numCols = seatMap[0].length;
        String s = "Row\t";
        // Generate the row labels based on the number of columns
        String rowLabels = "";
        
        for (int k = 0; k < numCols; k++) {
            rowLabels += (char)('a' + k) + "\t\t"; // Assuming 'a' is the starting letter
        }

        // Add row labels to the string
        s += "\t" + rowLabels + "\n";

        // Rest of your code remains the same
        for (int i = 0; i < seatMap.length; i++) {
            s += (i ) + "\t\t"; // Adding the row number
    
        for (int j = 0; j < seatMap[i].length; j++) {
            s += seatMap[i][j] + "\t";
        }
    
        s += "\n"; // Move to the next line
        }
        return s;
}

}
