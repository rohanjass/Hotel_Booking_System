//package com.example.hotelbooking.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDate;
//
//@Entity
//public class Booking {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String fullName;
//    private String email;
//    private String roomType;
//    private LocalDate checkInDate;
//    private LocalDate checkOutDate;
//    private String status; // Reserved / Cancelled
//
//    // Getters & setters
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getFullName() { return fullName; }
//    public void setFullName(String fullName) { this.fullName = fullName; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getRoomType() { return roomType; }
//    public void setRoomType(String roomType) { this.roomType = roomType; }
//
//    public LocalDate getCheckInDate() { return checkInDate; }
//    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }
//
//    public LocalDate getCheckOutDate() { return checkOutDate; }
//    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
//
//    public String getStatus() { return status; }
//    public void setStatus(String status) { this.status = status; }
//}
package com.example.hotelbooking.model;

import jakarta.persistence.*;

        import java.time.LocalDate;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String roomType;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
