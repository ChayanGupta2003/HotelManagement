package hbs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import hbs.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {}
