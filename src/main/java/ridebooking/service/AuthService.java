package ridebooking.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import ridebooking.dto.LoginRequest;
import ridebooking.entity.user;
import ridebooking.jwt.JwtUtil;
import ridebooking.repository.userRepository;

@Service
public class AuthService {
	@Autowired
	private userRepository userRepository;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private PasswordEncoder passwordEncoder;
	public String login(LoginRequest request) {

	    System.out.println("Email : " + request.getEmail());
	    System.out.println("Password : " + request.getPassword());

	    Optional<user> optionalUser = userRepository.findByEmail(request.getEmail());

	    if (optionalUser.isEmpty()) {
	        return "User not found";
	    }

	    user user = optionalUser.get();

	    System.out.println("DB Password : " + user.getPassword());

	    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	        return "Invalid Password";
	    }

	    String token = jwtUtil.generateToken(user.getEmail());

	    return token;
	}

}