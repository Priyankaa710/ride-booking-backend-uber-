package ridebooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ridebooking.entity.Ride;

public interface RideRepository extends JpaRepository<Ride, Long> {

}