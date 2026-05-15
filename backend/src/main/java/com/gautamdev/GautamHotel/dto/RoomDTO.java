package com.gautamdev.GautamHotel.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoomDTO {

    private Long id;
    private String roomType;
    private BigDecimal roomPrice;
    private String roomPhotoUrl;
    private String roomDescription;
    private List<BookingDTO> bookings;

    public Long getId() { return id; }
    public String getRoomType() { return roomType; }
    public BigDecimal getRoomPrice() { return roomPrice; }
    public String getRoomPhotoUrl() { return roomPhotoUrl; }
    public String getRoomDescription() { return roomDescription; }
    public List<BookingDTO> getBookings() { return bookings; }

    public void setId(Long id) { this.id = id; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setRoomPrice(BigDecimal roomPrice) { this.roomPrice = roomPrice; }
    public void setRoomPhotoUrl(String roomPhotoUrl) { this.roomPhotoUrl = roomPhotoUrl; }
    public void setRoomDescription(String roomDescription) { this.roomDescription = roomDescription; }
    public void setBookings(List<BookingDTO> bookings) { this.bookings = bookings; }
}
