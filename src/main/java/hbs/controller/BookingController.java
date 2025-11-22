package hbs.controller;

import hbs.model.Booking;
import hbs.repository.BookingRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
@CrossOrigin("*")   
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @PostMapping("/confirm")
    public Booking confirmBooking(@RequestBody Booking booking) {
        return bookingRepository.save(booking);
    }
}
