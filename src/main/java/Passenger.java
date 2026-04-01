/*
Name      : Abdullah Mohammed Alamri
Section   : CS5
Studint ID: 2335287
*/
public class Passenger {
    private String passportNumber;
    private String name;
    
    public Passenger(String passportNumber,String name){
        this.passportNumber = passportNumber;
        this.name = name;
    }
//------------------------------------------------------------------------------
    // getters
    
    public String getPassportNumber() {
        return passportNumber;
    }
//------------------------------------------------------------------------------
    public String getName() {
        return name;
    }
//------------------------------------------------------------------------------
    // setters
    
    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }
//------------------------------------------------------------------------------
    public void setName(String name) {
        this.name = name;
    }
//------------------------------------------------------------------------------   
    public void upDateDetails(String newName) {
        name = newName;
    }
//------------------------------------------------------------------------------
    //display values 
    
    public String toString() {
        return "PassportNumber is" + passportNumber + ", Name is" + name;
    }
//------------------------------------------------------------------------------    
}
