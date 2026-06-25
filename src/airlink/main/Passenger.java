package airlink.main;

public class Passenger {

    private int passengerId;
    private String passengerName;
    private int bookedFlightId;
    private String seatNo;

    public Passenger(int passengerId, String passengerName,
                     int bookedFlightId, String seatNo) {

        this.passengerId = passengerId;
        this.passengerName = passengerName;
        this.bookedFlightId = bookedFlightId;
        this.seatNo = seatNo;
    }

    public int getBookedFlightId() {
        return bookedFlightId;
    }

    @Override
    public String toString() {
        return "\nPassenger ID : " + passengerId +
                "\nPassenger Name : " + passengerName +
                "\nBooked Flight : " + bookedFlightId +
                "\nSeat Number : " + seatNo;
    }
}