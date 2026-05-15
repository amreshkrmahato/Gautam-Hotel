package com.gautamdev.GautamHotel.service.interfac;

import com.gautamdev.GautamHotel.dto.Response;
import com.gautamdev.GautamHotel.entity.Booking;

public interface IBookingService {

    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    Response findBookingByConfirmationCode(String confirmationCode);

    Response getAllBookings();

    Response cancelBooking(Long bookingId);
}
