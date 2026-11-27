package com.ridego.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="rides")
public class Ride {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="passenger_id") private User passenger;
 @ManyToOne @JoinColumn(name="driver_id") private User driver;
 @Column(nullable=false,length=500) private String pickup;
 @Column(nullable=false,length=500) private String destination;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal fare;
 @Enumerated(EnumType.STRING) private RideStatus status=RideStatus.REQUESTED;
 @Enumerated(EnumType.STRING) private PaymentMethod paymentMethod;
 @Enumerated(EnumType.STRING) private PaymentStatus paymentStatus=PaymentStatus.PENDING;
 private LocalDateTime createdAt=LocalDateTime.now();
 private LocalDateTime completedAt;
 public Ride() {}
 public Ride(User p,String pickup,String destination,BigDecimal fare,PaymentMethod method){this.passenger=p;this.pickup=pickup;this.destination=destination;this.fare=fare;this.paymentMethod=method;}
 public Long getId(){return id;} public User getPassenger(){return passenger;} public User getDriver(){return driver;}
 public String getPickup(){return pickup;} public String getDestination(){return destination;} public BigDecimal getFare(){return fare;}
 public RideStatus getStatus(){return status;} public PaymentMethod getPaymentMethod(){return paymentMethod;}
 public PaymentStatus getPaymentStatus(){return paymentStatus;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getCompletedAt(){return completedAt;}
 public void setDriver(User v){driver=v;} public void setStatus(RideStatus v){status=v;if(v==RideStatus.COMPLETED)completedAt=LocalDateTime.now();}
 public void setPaymentStatus(PaymentStatus v){paymentStatus=v;}
}
