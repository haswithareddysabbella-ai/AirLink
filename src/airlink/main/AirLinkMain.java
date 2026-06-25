package airlink.main;

import java.util.Scanner;

public class AirLinkMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Flight[] flights = new Flight[3];

        flights[0] = new Flight(
                101,
                "Indigo",
                "Hyderabad",
                "Delhi",
                "10:00 AM",
                "On Time");

        flights[1] = new Flight(
                102,
                "Air India",
                "Delhi",
                "Mumbai",
                "12:00 PM",
                "Delayed");

        flights[2] = new Flight(
                103,
                "SpiceJet",
                "Chennai",
                "Bangalore",
                "03:00 PM",
                "On Time");

        Passenger passenger = null;

        while (true) {

            System.out.println("\n===== AIRLINK =====");
            System.out.println("1. Passenger Management");
            System.out.println("2. Flight Details");
            System.out.println("3. Flight Analysis");
            System.out.println("4. Flight Schedule");
            System.out.println("5. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Passenger ID : ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Passenger Name : ");
                    String pname = sc.nextLine();

                    System.out.print("Book Flight ID (101-103) : ");
                    int fid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Seat Number : ");
                    String seat = sc.nextLine();

                    passenger = new Passenger(
                            pid,
                            pname,
                            fid,
                            seat);

                    System.out.println("Passenger Added Successfully");
                    break;

                case 2:

                    if (passenger == null) {
                        System.out.println("No Passenger Found");
                        break;
                    }

                    System.out.println(passenger);

                    for (Flight f : flights) {

                        if (f.getFlightId() ==
                                passenger.getBookedFlightId()) {

                            System.out.println(f);

                            if (f.getStatus()
                                    .equalsIgnoreCase("Delayed")) {

                                System.out.println(
                                        "\n*** FLIGHT DELAYED ***");

                                System.out.println(
                                        "1. Check updated departure time");
                                System.out.println(
                                        "2. Stay near boarding gate");
                                System.out.println(
                                        "3. Contact airline help desk");
                                System.out.println(
                                        "4. Request meal coupon");
                                System.out.println(
                                        "5. Rebook if delay exceeds 6 hours");
                            }
                        }
                    }

                    break;

                case 3:

                    System.out.println("\n===== FLIGHT ANALYSIS =====");

                    System.out.println(
                            "Total Flights : 3");

                    System.out.println(
                            "On Time Flights : 2");

                    System.out.println(
                            "Delayed Flights : 1");

                    System.out.println(
                            "Most Busy Route : Hyderabad -> Delhi");

                    System.out.println(
                            "Average Delay : 25 Minutes");

                    break;

                case 4:

                    System.out.println(
                            "\n===== FLIGHT SCHEDULE =====");

                    for (Flight f : flights) {
                        System.out.println(f);
                    }

                    break;

                case 5:

                    System.out.println(
                            "Thank You For Using AirLink");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}