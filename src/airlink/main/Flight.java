package airlink.main;

public class Flight {

    private int flightId;
    private String flightName;
    private String source;
    private String destination;
    private String departureTime;
    private String status;

    public Flight(int flightId, String flightName, String source,
                  String destination, String departureTime, String status) {

        this.flightId = flightId;
        this.flightName = flightName;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.status = status;
    }

    public int getFlightId() {
        return flightId;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "\nFlight ID : " + flightId +
                "\nFlight Name : " + flightName +
                "\nSource : " + source +
                "\nDestination : " + destination +
                "\nDeparture Time : " + departureTime +
                "\nStatus : " + status;
    }
}