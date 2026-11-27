package com.ridego.dto;
import jakarta.validation.constraints.*; import com.ridego.model.PaymentMethod;
public class RideDtos {
 public record CreateRideRequest(@NotBlank String pickup,@NotBlank String destination,@NotNull PaymentMethod paymentMethod){}
 public record StatusRequest(@NotBlank String status){}
 public record PaymentRequest(@NotNull PaymentMethod method){}
 public record DriverProfileRequest(@NotBlank String licenseNumber,@NotBlank String vehicleType,@NotBlank String vehicleModel,@NotBlank String vehicleNumber){}
}
