package com.popcornpal.dto;

public class SeatDTO {

    private Long seatId;  // Unique ID for each seat
    private String seatNumber;  // e.g., A1, B2
    private boolean isAvailable;  // Whether the seat is available for booking
    private boolean isFoodContains;  // Whether food is included with this seat
    private Integer price;  // Price of the seat

    // Getters and Setters
    public Long getSeatId() {
        return seatId;
    }

    public void setSeatId(Long seatId) {
        this.seatId = seatId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public boolean getIsFoodContains() {  // Getter for isFoodContains
        return isFoodContains;
    }

    public void setIsFoodContains(boolean isFoodContains) {  // Setter for isFoodContains
        this.isFoodContains = isFoodContains;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}