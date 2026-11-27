package com.ridego.controller;
import com.ridego.dto.RideDtos.DriverProfileRequest; import com.ridego.model.DriverProfile; import com.ridego.repository.DriverProfileRepository; import com.ridego.service.DriverService;
import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/drivers")
public class DriverController {
 private final DriverService service; private final DriverProfileRepository profiles;
 public DriverController(DriverService s,DriverProfileRepository p){service=s;profiles=p;}
 @PostMapping("/profile") public Object profile(@Valid @RequestBody DriverProfileRequest r){return service.save(r);}
 @PostMapping("/availability") public Object availability(@RequestParam boolean online){return service.availability(online);}
 @GetMapping("/pending") public Object pending(){return profiles.findByApprovedFalse();}
 @PostMapping("/{id}/approve") public Object approve(@PathVariable Long id){var p=profiles.findById(id).orElseThrow(()->new IllegalArgumentException("Driver profile not found"));p.setApproved(true);return profiles.save(p);}
}
