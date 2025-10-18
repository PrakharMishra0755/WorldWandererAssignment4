package flight;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FlightSearchTest {

    private FlightSearch fs;

    @BeforeEach
    void setUp() {
        fs = new FlightSearch();
    }

    // ✅ Valid test case
    @Test
    void testValidSearch() {
        assertTrue(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 2, 1, 0));
    }

    // ❌ Condition 1: total passengers out of range
    @Test
    void testInvalidPassengerCount() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 0, 0, 0));
    }

    // ❌ Condition 2: child in emergency row
    @Test
    void testChildInEmergencyRow() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", true, "25/12/2025", "mel", "economy", 1, 1, 0));
    }

    // ❌ Condition 3: infant in business class
    @Test
    void testInfantInBusinessClass() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "business", 1, 0, 1));
    }

    // ❌ Condition 4: too many children per adult
    @Test
    void testTooManyChildrenPerAdult() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 1, 3, 0));
    }

    // ❌ Condition 5: too many infants per adult
    @Test
    void testTooManyInfantsPerAdult() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "economy", 1, 0, 2));
    }

    // ❌ Condition 6: departure date in the past
    @Test
    void testDepartureInPast() {
        assertFalse(fs.runFlightSearch("20/12/2023", "syd", false, "25/12/2023", "mel", "economy", 2, 0, 0));
    }

    // ❌ Condition 7: invalid date format
    @Test
    void testInvalidDateFormat() {
        assertFalse(fs.runFlightSearch("2025-12-20", "syd", false, "2025-12-25", "mel", "economy", 2, 0, 0));
    }

    // ❌ Condition 8: return date before departure
    @Test
    void testReturnBeforeDeparture() {
        assertFalse(fs.runFlightSearch("25/12/2025", "syd", false, "20/12/2025", "mel", "economy", 2, 0, 0));
    }

    // ❌ Condition 9: invalid seating class
    @Test
    void testInvalidSeatingClass() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", false, "25/12/2025", "mel", "luxury", 2, 0, 0));
    }

    // ❌ Condition 10: emergency row in non-economy
    @Test
    void testEmergencyRowInBusiness() {
        assertFalse(fs.runFlightSearch("20/12/2025", "syd", true, "25/12/2025", "mel", "business", 2, 0, 0));
    }

    // ❌ Condition 11: invalid airport codes
    @Test
    void testInvalidAirports() {
        assertFalse(fs.runFlightSearch("20/12/2025", "abc", false, "25/12/2025", "xyz", "economy", 2, 0, 0));
    }
}
