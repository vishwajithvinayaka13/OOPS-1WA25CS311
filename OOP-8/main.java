//Develop a Java program to simulate a Bus Reservation System where multiple customers attempt to book the same seat simultaneously. Create a class BusReservation to maintain seat details and demonstrate the occurrence of a race condition when synchronization is not used and how synchronization ensures safe access to the shared resource.
public class BusReservation {
    private int seatNo;

    BusReservation(int seatNo) {
        this.seatNo = seatNo;
    }

    // Without Synchronization
    public void bookSeat(String customerName) {
        System.out.println(customerName + " is trying to book seat " + seatNo);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Race condition occurs here
        System.out.println(customerName + " has booked seat " + seatNo);
    }

    public static void main(String[] args) {
        BusReservation bus = new BusReservation(10);

        // Multiple threads booking the same seat
        Thread t1 = new Thread( () -> bus.bookSeat("Customer 1") );
        Thread t2 = new Thread( () -> bus.bookSeat("Customer 2") );
        Thread t3 = new Thread( () -> bus.bookSeat("Customer 3") );

        t1.start();
        t2.start();
        t3.start();
    }
}