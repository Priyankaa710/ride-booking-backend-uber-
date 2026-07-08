package ridebooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import ridebooking.entity.Ride;
import ridebooking.service.RideService;

@RestController
@RequestMapping("/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping
    public Ride createRide(@RequestBody Ride ride) {
        return rideService.saveRide(ride);
    }

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }

    @GetMapping("/{id}")
    public Ride getRideById(@PathVariable Long id) {
        return rideService.getRideById(id);
    }
    @PostMapping("/book/{userId}")
    public Ride bookRide(@PathVariable Long userId,
                         @RequestBody Ride ride) {

        return rideService.bookRide(userId, ride);
    }
    @PutMapping("/complete/{rideId}")
    public Ride completeRide(@PathVariable Long rideId) {
        return rideService.completeRide(rideId);
    }
    @PutMapping("/cancel/{rideId}")
    public Ride cancelRide(@PathVariable Long rideId) {
        return rideService.cancelRide(rideId);
    }
}