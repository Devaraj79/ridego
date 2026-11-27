package com.ridego.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="driver_profiles")
public class DriverProfile {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="user_id",unique=true) private User user;
 private String licenseNumber;
 private String vehicleType;
 private String vehicleModel;
 private String vehicleNumber;
 private boolean available=false;
 private boolean approved=false;
 private double rating=5.0;
 private LocalDateTime updatedAt=LocalDateTime.now();
 public DriverProfile() {}
 public DriverProfile(User u,String license,String type,String model,String number){user=u;licenseNumber=license;vehicleType=type;vehicleModel=model;vehicleNumber=number;}
 public Long getId(){return id;} public User getUser(){return user;} public String getLicenseNumber(){return licenseNumber;}
 public String getVehicleType(){return vehicleType;} public String getVehicleModel(){return vehicleModel;}
 public String getVehicleNumber(){return vehicleNumber;} public boolean isAvailable(){return available;}
 public boolean isApproved(){return approved;} public double getRating(){return rating;}
 public void setAvailable(boolean v){available=v;updatedAt=LocalDateTime.now();}
 public void setApproved(boolean v){approved=v;} 
}
