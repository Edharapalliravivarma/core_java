package com.codegnan;

import java.util.ArrayList;
import java.util.Scanner;

import com.entity.Passenger;
import com.entity.Ticket;

public class RailwayReservationSystem {

    static ArrayList<Ticket> tickets = new ArrayList<>();

    static int passengerCounter = 1;
    static int ticketCounter = 1001;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                bookTicket(sc);
                break;

            case 2:
                viewTickets();
                break;

            case 3:
                cancelTicket(sc);
                break;

            case 4:
                System.out.println("Thank You!");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }

    public static void bookTicket(Scanner sc) {

        sc.nextLine();

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Train Name: ");
        String train = sc.nextLine();

        System.out.print("Source: ");
        String source = sc.nextLine();

        System.out.print("Destination: ");
        String destination = sc.nextLine();

        Passenger passenger = new Passenger(
                passengerCounter++,
                name,
                age,
                gender);

        Ticket ticket = new Ticket(
                ticketCounter++,
                passenger,
                train,
                source,
                destination);

        tickets.add(ticket);

        System.out.println("\nTicket Booked Successfully!");
        System.out.println("Ticket ID: " + ticket.getTicketId());
    }

    public static void viewTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No Tickets Booked.");
            return;
        }

        for (Ticket t : tickets) {

            System.out.println("\n-------------------------");
            System.out.println("Ticket ID : " + t.getTicketId());
            System.out.println("Passenger : " + t.getPassenger().getName());
            System.out.println("Age       : " + t.getPassenger().getAge());
            System.out.println("Gender    : " + t.getPassenger().getGender());
            System.out.println("Train     : " + t.getTrainName());
            System.out.println("Source    : " + t.getSource());
            System.out.println("Destination : " + t.getDestination());
            System.out.println("-------------------------");
        }
    }

    public static void cancelTicket(Scanner sc) {

        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < tickets.size(); i++) {

            if (tickets.get(i).getTicketId() == id) {

                tickets.remove(i);
                found = true;

                System.out.println("Ticket Cancelled Successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Ticket Not Found!");
        }
    }
}