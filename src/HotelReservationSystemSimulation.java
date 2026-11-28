/*
 * NAMES:
      CHARLS JOSHUA CONSOLACION
      ISAAC HEINRICH MACAPAGAL
      NATE DANNIEL PRE
      RAYNE CHRISTLER PULMANO
      ADRIEL AKIRA TANTAY
 * PROGRAMMING DATE: November 28, 2026
 * ACTIVITY NAME AND NUMBER: FINAL PROGRAMMING FINAL PROJECT

The simulation will only cover a period of 10 days. You can set the dates.
There are only 3 Room Types: Standard, Deluxe, and Suite. Standard: 15 Rooms @ ₱2,500/night, Deluxe: 10 Rooms @
₱4,000/night and Suite: 5 Rooms @ ₱8,000/night. Inventory: Total of 30 rooms. Each room has a unique Room Number (e.g.,
S101, D201, T301).
Charges: A fixed tax rate of 10% applies to the final bill (subtotal + service fee). A fixed service fee of ₱250 per booking (flat rate,
not per night).
Status: Each room can be either 'Available', 'Booked' (reserved), or 'Occupied' (checked-in).
Specific requirement for Array Implementation: Room Type and Catalog/inventory, Guest Reservations/Occupancy status
Processes
1. Main Menu
Input: User selects one of the following: 1. Check Room Availability, 2. Make New Reservation, 3. Check-In Guest, 4. Check-Out
Guest / Generate Bill.
Process: Display selected option and prompt for next input.
Output: Display menu options and the user's selected choice.
2. Check Room Availability
Input: Room Type (Standard, Deluxe, or Suite).
Process: Check all available rooms of the requested type and count how many rooms are marked as 'Available' or 'Booked' (but
not 'Occupied').
Output: Display a list showing: Room Type, Total Rooms, Available Rooms, and Price per Night.
3. Make New Reservation
Input: Input Guest Name, Room Type, Nights Booked.
Process: Check Availability: Find the first available room of the requested type (status must be 'Available'). Calculate reservation
fee (room rate only) and process payment. Update Status of specific room as 'Booked' and assign the Guest Name and details.
Output: Show Reservation Summary: Guest Name, Room Type, Room Number assigned and Total reservation fee.
4. Check-In Guest (walk-in)
Input: input Guest Name, Room type and number, and payment (room only)
Process: Verify room availability. Update room status to 'Occupied'.
Output: Display "Check-In Successful”, Guest [Name] is now occupying Room [Number].
5. Check-Out Guest / Generate Bill
Input: Input room number and payment
Process: Calculate Final Bill by adding Service Fee and tax. Process Payment & Change: Handle payment input and change
calculation. Update room status.

Output: Print a detailed Final Bill showing: Subtotal, Service Fee (₱250), Tax (10%), Total Amount Due, Amount Paid, Change
Due. Display "Check-Out Complete. Room [Number] is now available."
6. Payment
Input: Enter payment amount
Process: Simulate payment success/failure. Calculate change if overpaid.
Output: “Payment Successful!” or “Payment Failed” - “Transaction Confirmed” with details
*/

import java.time.LocalDate;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class HotelReservationSystemSimulation {
    static void main() {
        Scanner keyboard = new Scanner(System.in);
        LocalDate day = LocalDate.now();
        byte choice;
        String[][] deluxeRooms = {
                {"D101","Occupied","","","","","","","","",""},
                {"D102","Occupied","","","","","","","","",""},
                {"D103","","","","","","","Booked","","",""},
                {"D104","","","","","","","","","",""},
                {"D105","","","","","","","","Booked","",""},
                {"D106","","","","","","","","","",""},
                {"D107","","","","","","","","","",""},
                {"D108","","","","","Booked","","","","",""},
                {"D109","","","","","","","","Booked","",""},
                {"D110","","","","","","","","","",""}
        };
        String[][] suiteRooms = {
                {"T101","","","","","","","","","",""},
                {"T102","","","","","","","","","",""},
                {"T103","","","","","","","","","",""},
                {"T104","","","","","","","","","",""},
                {"T105","","","Booked","","","","","","",""}
        };
         do {
             displayMenu();
             System.out.print("     Enter your Choice (1-4): "); // 5 blank space for alignment
             try {
                 choice = Byte.parseByte(keyboard.nextLine());
                 if (!(choice>=1 && choice<=4)) {
                     System.out.println("     That is not an option! Please Try Again!"); // 5 blank space for alignment
                     choice = 0;
                 }
             } catch (NumberFormatException e) {
                 System.out.println("     That is not an option! Please Try Again!"); // 5 blank space for alignment
                 choice = 0;
             }
         } while (choice==0);
        displayRoomAvailability(suiteRooms, day);
    }
    public static void displayMenu() {
        System.out.print(
                """
                     \s
                     Welcome to the Grand Hotel System\s
                     Please Select an Option:\s
                     1. Check Room Availability\s
                     2. Make New Reservation\s
                     3. Check-In Guest (Walk-in)\s
                     4. Check-Out Guest / Generate Bill\s
                """
        );
    }

    public static void displayRoomAvailability(String[][] rooms, LocalDate day) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("MMM dd");
        System.out.println();
        System.out.printf("%-5s%-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s%n", "", "", day.plusDays(1).format(format), day.plusDays(2).format(format), day.plusDays(3).format(format), day.plusDays(4).format(format), day.plusDays(5).format(format), day.plusDays(6).format(format), day.plusDays(7).format(format), day.plusDays(8).format(format), day.plusDays(9).format(format), day.plusDays(10).format(format));
        for (String[] room : rooms) {
            System.out.printf("%-5s%-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s%n", "", room[0], room[1], room[2], room[3], room[4], room[5], room[6], room[7], room[8], room[9], room[10]);
        }
    }
}
