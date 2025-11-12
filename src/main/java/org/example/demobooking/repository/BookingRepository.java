package org.example.demobooking.repository;

import org.example.demobooking.model.Bookings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface BookingRepository extends JpaRepository<Bookings, Integer> {
}
