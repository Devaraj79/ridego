package com.ridego.service;
import com.ridego.dto.RideDtos.*; import com.ridego.model.*; import com.ridego.repository.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.*; import java.util.*;
@Service
public class RideService {
 private final RideRepository rides; private final DriverProfileRepository drivers; private final CurrentUser current;
 public RideService(RideRepository r,DriverProfileRepository d,CurrentUser c){rides=r;drivers=d;current=c;}
 public Map<String,Object> estimate(String pickup,String destination){
  if(pickup==null||pickup.isBlank()||destination==null||destination.isBlank())throw new IllegalArgumentException("Pickup and destination are required");
  // Demo-only estimate: replace with a real routing/distance API before production.
  double km=Math.max(2,Math.min(35,(pickup.length()+destination.length())*0.65));
  BigDecimal fare=BigDecimal.valueOf(40+km*14).setScale(2,RoundingMode.HALF_UP);
  return Map.of("distanceKm",Math.round(km*10.0)/10.0,"fare",fare,"currency","INR","note","Approximate demo estimate; live route distance is not connected.");
 }
 public Ride create(CreateRideRequest r){var e=estimate(r.pickup(),r.destination());return rides.save(new Ride(current.get(),r.pickup(),r.destination(),(BigDecimal)e.get("fare"),r.paymentMethod()));}
 public List<Ride> mine(){User u=current.get();return u.getRole()==Role.DRIVER?rides.findByDriverIdOrderByCreatedAtDesc(u.getId()):rides.findByPassengerIdOrderByCreatedAtDesc(u.getId());}
 public List<Ride> available(){return rides.findByStatusOrderByCreatedAtDesc(RideStatus.REQUESTED);}
 @Transactional public Ride accept(Long id){User u=current.get();var p=drivers.findByUserId(u.getId()).orElseThrow(()->new IllegalArgumentException("Complete driver profile first"));
  if(!p.isApproved())throw new IllegalArgumentException("Driver account is awaiting admin approval");
  if(!p.isAvailable())throw new IllegalArgumentException("Set yourself online first");
  Ride r=rides.findById(id).orElseThrow(()->new IllegalArgumentException("Ride not found"));
  if(r.getStatus()!=RideStatus.REQUESTED||r.getDriver()!=null)throw new IllegalArgumentException("Ride is no longer available");
  r.setDriver(u);r.setStatus(RideStatus.ACCEPTED);return rides.save(r);}
 @Transactional public Ride reject(Long id){Ride r=rides.findById(id).orElseThrow(()->new IllegalArgumentException("Ride not found"));if(r.getStatus()!=RideStatus.REQUESTED)throw new IllegalArgumentException("Ride is no longer available");r.setStatus(RideStatus.REJECTED);return rides.save(r);}
 @Transactional public Ride status(Long id,String status){User u=current.get();Ride r=rides.findById(id).orElseThrow(()->new IllegalArgumentException("Ride not found"));
  if(r.getDriver()==null||!r.getDriver().getId().equals(u.getId()))throw new IllegalArgumentException("This ride is not assigned to you");
  RideStatus next=RideStatus.valueOf(status.toUpperCase());
  boolean ok=switch(r.getStatus()){case ACCEPTED->next==RideStatus.ARRIVED||next==RideStatus.CANCELLED;case ARRIVED->next==RideStatus.IN_PROGRESS||next==RideStatus.CANCELLED;case IN_PROGRESS->next==RideStatus.COMPLETED;default->false;};
  if(!ok)throw new IllegalArgumentException("Invalid ride status transition");r.setStatus(next);return rides.save(r);}
 @Transactional public Ride payment(Long id,PaymentMethod method){User u=current.get();Ride r=rides.findById(id).orElseThrow(()->new IllegalArgumentException("Ride not found"));
  if(!r.getPassenger().getId().equals(u.getId()))throw new IllegalArgumentException("Only the passenger can pay");
  if(r.getStatus()!=RideStatus.COMPLETED)throw new IllegalArgumentException("Payment is available after ride completion");
  r.setPaymentStatus(method==PaymentMethod.CASH?PaymentStatus.PAID:PaymentStatus.PENDING);
  // ONLINE is intentionally a demo pending state. A verified Razorpay order/signature must mark it paid.
  return rides.save(r);}
}
