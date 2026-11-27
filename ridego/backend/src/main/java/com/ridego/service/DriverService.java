package com.ridego.service;
import com.ridego.dto.RideDtos.DriverProfileRequest; import com.ridego.model.*; import com.ridego.repository.*;
import org.springframework.stereotype.Service;
@Service
public class DriverService {
 private final DriverProfileRepository profiles; private final CurrentUser current;
 public DriverService(DriverProfileRepository p,CurrentUser c){profiles=p;current=c;}
 public DriverProfile save(DriverProfileRequest r){User u=current.get();if(u.getRole()!=Role.DRIVER)throw new IllegalArgumentException("Only driver accounts can submit driver details");
  var p=profiles.findByUserId(u.getId()).orElse(new DriverProfile(u,r.licenseNumber(),r.vehicleType(),r.vehicleModel(),r.vehicleNumber()));
  // Existing profiles can be resubmitted; admin approval is reset.
  if(profiles.existsById(p.getId()==null?-1:p.getId())){throw new IllegalArgumentException("Profile already exists; contact admin to update details");}
  return profiles.save(p);}
 public DriverProfile availability(boolean available){var p=profiles.findByUserId(current.get().getId()).orElseThrow(()->new IllegalArgumentException("Submit driver profile first"));if(!p.isApproved()&&available)throw new IllegalArgumentException("Your driver account is not approved yet");p.setAvailable(available);return profiles.save(p);}
}
