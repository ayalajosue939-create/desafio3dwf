package sv.edu.udb.service;

import sv.edu.udb.entity.Booking;

import java.util.List;

public interface BookingService {

    List<Booking> getAllBookings();

    Booking createBooking(Booking booking);
}