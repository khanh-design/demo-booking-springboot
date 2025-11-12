package org.example.demobooking.controller;

import org.example.demobooking.model.Bookings;
import org.example.demobooking.service.impl.BookingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    @Autowired
    private BookingServiceImpl bookingService;

    @GetMapping
    public ResponseEntity<Iterable<Bookings>> findAllBookings(){
        List<Bookings> bookings = (List<Bookings>) bookingService.findAll();
        if(bookings.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new  ResponseEntity<>(bookings, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bookings> findBookingById(@PathVariable Long id){
        Optional<Bookings> bookingsOptional = bookingService.findById(id);
        if(!bookingsOptional.isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(bookingsOptional.get(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Bookings> saveBooking(@RequestBody Bookings bookings){
        return new ResponseEntity<>(bookingService.save(bookings), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bookings> updateBooking(@PathVariable Long id, @RequestBody Bookings bookings){
        Optional<Bookings> bookingsOptional = bookingService.findById(id);
        if(!bookingsOptional.isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        bookings.setId(bookingsOptional.get().getId());
        return new ResponseEntity<>(bookingService.save(bookings), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Bookings> deleteBooking(@PathVariable Long id){
        Optional<Bookings> bookingsOptional = bookingService.findById(id);
        if(!bookingsOptional.isPresent()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        bookingService.delete(id);
        return new ResponseEntity<>(bookingsOptional.get(), HttpStatus.OK);
    }
}
