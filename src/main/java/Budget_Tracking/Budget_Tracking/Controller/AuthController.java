package Budget_Tracking.Budget_Tracking.Controller;

import Budget_Tracking.Budget_Tracking.DTOs.LoginRequest;
import Budget_Tracking.Budget_Tracking.DTOs.LoginResponse;
import Budget_Tracking.Budget_Tracking.DTOs.SignupRequest;
import Budget_Tracking.Budget_Tracking.Entity.User;
import Budget_Tracking.Budget_Tracking.Repository.UserRepository;

import Budget_Tracking.Budget_Tracking.Services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest signupRequest){

        return authService.signup(signupRequest);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){

        User user =authService.Login(request.getEmail(), request.getPassword());


        return ResponseEntity.ok(new LoginResponse("LOGIN_SUCCESS",user.getName())
        );
    }

}
