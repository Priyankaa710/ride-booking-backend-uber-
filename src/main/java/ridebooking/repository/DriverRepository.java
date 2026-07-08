package ridebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ridebooking.entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {
	Driver findByAvailableTrue();

}