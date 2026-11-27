package com.ridego.controller;
import com.ridego.dto.RideDtos.*; import com.ridego.service.RideService;
import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/rides")
public class RideController {
 private final RideService service; public RideController(RideService s){service=s;}
 @GetMapping("/estimate") public Object estimate(@RequestParam String pickup,@RequestParam String destination){return service.estimate(pickup,destination);}
 @PostMapping public Object create(@Valid @RequestBody CreateRideRequest r){return service.create(r);}
 @GetMapping("/my") public Object mine(){return service.mine();}
 @GetMapping("/available") public Object available(){return service.available();}
 @PostMapping("/{id}/accept") public Object accept(@PathVariable Long id){return service.accept(id);}
 @PostMapping("/{id}/reject") public Object reject(@PathVariable Long id){return service.reject(id);}
 @PostMapping("/{id}/status") public Object status(@PathVariable Long id,@Valid @RequestBody StatusRequest r){return service.status(id,r.status());}
 @PostMapping("/{id}/payment") public Object payment(@PathVariable Long id,@Valid @RequestBody PaymentRequest r){return service.payment(id,r.method());}
}
