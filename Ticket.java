package com.entity;

public class Ticket {

    private int ticketId;
    private Passenger passenger;
    private String trainName;
    private String source;
    private String destination;

    public Ticket(int ticketId, Passenger passenger,
                  String trainName,
                  String source,
                  String destination) {

        this.ticketId = ticketId;
        this.passenger = passenger;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
    }

    public int getTicketId() {
        return ticketId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }
}