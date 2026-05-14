package sv.edu.udb.service.Impl;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import sv.edu.udb.entity.Booking;

import sv.edu.udb.repository.BookingRepository;

import sv.edu.udb.service.BookingService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public List<Booking> getAllBookings() {

        return bookingRepository.findAll();
    }

    @Override
    public Booking createBooking(Booking booking) {
        booking.setBookingDate(LocalDateTime.now());

        // Calcular monto total
        if (booking.getEvent() != null && booking.getQuantity() != null) {
            BigDecimal price = booking.getEvent().getPricePerTicket();
            booking.setTotalAmount(price.multiply(BigDecimal.valueOf(booking.getQuantity())));
        }

        return bookingRepository.save(booking);
    }
}