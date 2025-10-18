package flight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class FlightSearch {
   private String  departureDate;
   private String  departureAirportCode;
   private boolean emergencyRowSeating;
   private String  returnDate;
   private String  destinationAirportCode; 
   private String  seatingClass;
   private int     adultPassengerCount;
   private int     childPassengerCount;
   private int     infantPassengerCount;

   public boolean runFlightSearch(String departureDate,    String departureAirportCode,   boolean emergencyRowSeating, 
                                  String returnDate,       String destinationAirportCode, String seatingClass, 
                                  int adultPassengerCount, int childPassengerCount,       int infantPassengerCount) {

      // Convert string inputs to lowercase for consistency
      departureAirportCode = departureAirportCode.toLowerCase();
      destinationAirportCode = destinationAirportCode.toLowerCase();
      seatingClass = seatingClass.toLowerCase();

      // ----------- Condition 1: Passenger total 1–9 -----------
      int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
      if (totalPassengers < 1 || totalPassengers > 9) return false;

      // ----------- Condition 2: Children not in emergency or first class -----------
      if (childPassengerCount > 0 && (emergencyRowSeating || seatingClass.equals("first"))) return false;

      // ----------- Condition 3: Infants not in emergency or business class -----------
      if (infantPassengerCount > 0 && (emergencyRowSeating || seatingClass.equals("business"))) return false;

      // ----------- Condition 4: Each adult can supervise up to 2 children -----------
      if (childPassengerCount > adultPassengerCount * 2) return false;
      if (adultPassengerCount == 0 && childPassengerCount > 0) return false;

      // ----------- Condition 5: Each adult can supervise only 1 infant -----------
      if (infantPassengerCount > adultPassengerCount) return false;

      // ----------- Conditions 6–8: Date validation -----------
      LocalDate depDate, retDate;
      try {
         DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
         depDate = LocalDate.parse(departureDate, fmt);
         retDate = LocalDate.parse(returnDate, fmt);
         LocalDate today = LocalDate.now();

         if (depDate.isBefore(today)) return false;
         if (retDate.isBefore(depDate)) return false;

      } catch (DateTimeParseException e) {
         return false;
      }

      // ----------- Condition 9: Valid seating class -----------
      List<String> validClasses = Arrays.asList("economy", "premium economy", "business", "first");
      if (!validClasses.contains(seatingClass)) return false;

      // ----------- Condition 10: Emergency row only allowed in economy -----------
      if (emergencyRowSeating && !seatingClass.equals("economy")) return false;

      // ----------- Condition 11: Valid airport codes and not same -----------
      List<String> validAirports = Arrays.asList("syd", "mel", "lax", "cdg", "del", "pvg", "doh");
      if (!validAirports.contains(departureAirportCode) || !validAirports.contains(destinationAirportCode)) return false;
      if (departureAirportCode.equals(destinationAirportCode)) return false;

      // ----------- All conditions passed: initialize attributes -----------
      this.departureDate = departureDate;
      this.departureAirportCode = departureAirportCode;
      this.emergencyRowSeating = emergencyRowSeating;
      this.returnDate = returnDate;
      this.destinationAirportCode = destinationAirportCode;
      this.seatingClass = seatingClass;
      this.adultPassengerCount = adultPassengerCount;
      this.childPassengerCount = childPassengerCount;
      this.infantPassengerCount = infantPassengerCount;

      return true;
   }

   // Optional main method for quick testing
   public static void main(String[] args) {
      FlightSearch fs = new FlightSearch();
      boolean result = fs.runFlightSearch(
          "20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 2, 1, 0);
      System.out.println("Result: " + result);
   }
}
