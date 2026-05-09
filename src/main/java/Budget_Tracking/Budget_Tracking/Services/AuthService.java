package Budget_Tracking.Budget_Tracking.Services;


import Budget_Tracking.Budget_Tracking.DTOs.SignupRequest;
import Budget_Tracking.Budget_Tracking.Entity.User;
import Budget_Tracking.Budget_Tracking.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    //signup
    public String signup(SignupRequest request){
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            return "Email is already presenst";
        }
        if ((userRepository.findByMobile(request.getMobile())).isPresent()){
            return "Mobile number is already present";
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setMobile(request.getMobile());
        user.setPassword(request.getPassword());
        userRepository.save(user);
        return "Signup successfully";
    }
    //login
    public User Login(String email, String password) {
        User user =userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("Invalid Email"));
        if(!user.getPassword().equals(password)){
            throw new RuntimeException("invalid password");
        };
         return user;
        }
    }

