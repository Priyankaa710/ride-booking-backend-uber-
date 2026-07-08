package ridebooking.controller;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import ridebooking.repository.userRepository;
import org.springframework.web.bind.annotation.*;

import ridebooking.entity.user;
import ridebooking.service.userService;

@RestController
@RequestMapping("/users")
public class userController {

    @Autowired
    private userService userService;
    @Autowired
    private userRepository userRepository;

    @PostMapping
    public user createUser(@RequestBody user user) {
        return userService.saveUser(user);
    }
    @GetMapping
    public List<user> getAllUsers() {
        return userRepository.findAll();
    }
    @GetMapping("/{id}")
    public user getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    @PutMapping("/{id}")
    public user updateUser(@PathVariable Long id,
                           @RequestBody user updatedUser) {

        return userService.updateUser(id, updatedUser);
    }
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully";
    }
}