package com.ridego.repository;
import com.ridego.model.DriverProfile; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface DriverProfileRepository extends JpaRepository<DriverProfile,Long>{
 Optional<DriverProfile> findByUserId(Long userId);
 List<DriverProfile> findByApprovedFalse();
 List<DriverProfile> findByApprovedTrueAndAvailableTrue();
}
