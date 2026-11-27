package com.ridego.repository;
import com.ridego.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface RideRepository extends JpaRepository<Ride,Long>{
 List<Ride> findByPassengerIdOrderByCreatedAtDesc(Long id);
 List<Ride> findByDriverIdOrderByCreatedAtDesc(Long id);
 List<Ride> findByStatusOrderByCreatedAtDesc(RideStatus status);
 long countByStatus(RideStatus status);
}
