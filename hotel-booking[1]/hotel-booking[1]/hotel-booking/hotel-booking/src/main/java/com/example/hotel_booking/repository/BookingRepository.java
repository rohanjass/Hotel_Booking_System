//package com.example.hotelbooking.repository;
//
//import com.example.hotelbooking.model.Booking;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface BookingRepository extends JpaRepository<Booking, Long> {
//}


//package com.example.hotelbooking.repository;
//
//import com.example.hotelbooking.model.Booking;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//@Repository
//public interface BookingRepository extends JpaRepository<Booking, Long> {
//}










package com.example.hotelbooking.repository;

import com.example.hotelbooking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // JpaRepository provides basic CRUD operations
    // You can add custom query methods here if needed
}


