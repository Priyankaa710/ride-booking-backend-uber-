package ridebooking.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ridebooking.entity.user;
import ridebooking.repository.userRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class userService {
	@Autowired
	private userRepository userRepository;
	public user saveUser(user user) {

	    user.setPassword(passwordEncoder.encode(user.getPassword()));

	    return userRepository.save(user);
	}
	public user getUserById(Long id) {
	    return userRepository.findById(id).orElse(null);
	}
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	public user updateUser(Long id, user updatedUser) {

	    user existingUser = userRepository.findById(id).orElse(null);

	    if (existingUser != null) {
	        existingUser.setName(updatedUser.getName());
	        existingUser.setEmail(updatedUser.getEmail());

	        return userRepository.save(existingUser);
	    }

	    return null;
	}
	public void deleteUser(Long id) {
	    userRepository.deleteById(id);
	}

}
