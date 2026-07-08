package ridebooking.service;

import java.util.List;
import ridebooking.entity.Driver;
import ridebooking.entity.user;
import ridebooking.repository.DriverRepository;
import ridebooking.repository.userRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ridebooking.entity.Ride;
import ridebooking.repository.RideRepository;

@Service
public class RideService {
	
	@Autowired
	private DriverRepository driverRepository;

	@Autowired
	private userRepository userRepository;

    @Autowired
    private RideRepository rideRepository;

    public Ride saveRide(Ride ride) {
        return rideRepository.save(ride);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public Ride getRideById(Long id) {
        return rideRepository.findById(id).orElse(null);
        
    }
    public Ride bookRide(Long userId, Ride ride) {

        // 1. User shodha
        user existingUser = userRepository.findById(userId).orElse(null);

        if (existingUser == null) {
            return null;
        }

        // 2. Available Driver shodha
        Driver driver = driverRepository.findByAvailableTrue();

        if (driver == null) {
            return null;
        }

        // 3. User ani Driver Ride la assign kara
        ride.setUser(existingUser);
        ride.setDriver(driver);

        // 4. Ride status set kara
        ride.setStatus("BOOKED");

        // 5. Driver unavailable kara
        driver.setAvailable(false);
        driverRepository.save(driver);

        // 6. Ride save kara
        return rideRepository.save(ride);
    }
    public Ride completeRide(Long rideId) {

        // Ride shodha
        Ride ride = rideRepository.findById(rideId).orElse(null);

        if (ride == null) {
            return null;
        }

        // Status update kara
        ride.setStatus("COMPLETED");

        // Driver punha available kara
        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driverRepository.save(driver);

        // Ride save kara
        return rideRepository.save(ride);
    }
    public Ride cancelRide(Long rideId) {

        // Ride shodha
        Ride ride = rideRepository.findById(rideId).orElse(null);

        if (ride == null) {
            return null;
        }

        // Status change kara
        ride.setStatus("CANCELLED");

        // Driver available kara
        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driverRepository.save(driver);

        // Ride save kara
        return rideRepository.save(ride);
    }
    
}