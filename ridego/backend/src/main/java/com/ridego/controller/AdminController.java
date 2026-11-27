package com.ridego.controller;
import com.ridego.model.RideStatus; import com.ridego.repository.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final UserRepository users; private final RideRepository rides; private final DriverProfileRepository drivers;
 public AdminController(UserRepository u,RideRepository r,DriverProfileRepository d){users=u;rides=r;drivers=d;}
 @GetMapping("/summary") public Object summary(){return Map.of("users",users.count(),"drivers",drivers.count(),"rides",rides.count(),"requestedRides",rides.countByStatus(RideStatus.REQUESTED),"completedRides",rides.countByStatus(RideStatus.COMPLETED));}
 @GetMapping("/rides") public Object allRides(){return rides.findAll();}
 @GetMapping("/users") public Object allUsers(){return users.findAll().stream().map(u->Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole().name())).toList();}
}
