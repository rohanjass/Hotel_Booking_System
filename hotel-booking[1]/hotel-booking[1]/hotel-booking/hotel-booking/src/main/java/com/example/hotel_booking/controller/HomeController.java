//package com.example.hotelbooking.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//
//@Controller
//public class HomeController {
//
//    @GetMapping("/")
//    public String home() {
//        return "index"; // loads index.html
//    }
//
//    @GetMapping("/rooms")
//    public String rooms() {
//        return "rooms"; // loads rooms.html
//    }
//
////    @GetMapping("/reservations")
////    public String reservations() {
////        return "reservations"; // loads reservations.html
////    }
//}
//








package com.example.hotelbooking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/rooms")
    public String rooms() {
        return "rooms";
    }

}










