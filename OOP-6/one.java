//Develop a Java program to create a class Reservation in Railway Reservation Management System with methods to reserve seats. The application should: Handle invalid seat numbers. Handle incorrect user input. Throw a custom exception SeatAlreadyBookedException. Use multiple catch clauses. Use finally to display transaction completion status.

import java.util.*;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private static final int TOTAL_SEATS = 10;
    private boolean[] seats = new boolean[TOTAL_SEATS + 1]; 

    public void bookSeat(int seatNumber) throws SeatAlreadyBookedException {
        
        if (seatNumber <= 0 || seatNumber > TOTAL_SEATS) {
            throw new IllegalArgumentException("Invalid seat number. Please choose between 1 and " + TOTAL_SEATS);
        }

        
        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }

        
        seats[seatNumber] = true;
        System.out.println("Seat " + seatNumber + " successfully booked.");
    }
}


public class one {
    public static void main(String[] args) {
        Reservation railway = new Reservation();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Railway Reservation ---");
            System.out.print("Enter seat number to book (or 'exit'): ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                running = false;
                System.out.println("Exiting program.");
                continue;
            }

            try {
                
                int seat = Integer.parseInt(input);
                
                
                railway.bookSeat(seat);

            
            } catch (NumberFormatException e) {
                System.err.println("Error: Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.err.println("Booking Failed: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("An unexpected error occurred: " + e.getMessage());
            } finally {
                
                System.out.println("Status: Transaction processed.");
            }
        }
        sc.close();
    }
}