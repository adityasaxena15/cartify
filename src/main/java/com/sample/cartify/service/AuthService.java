package com.sample.cartify.service;

import com.sample.cartify.dto.LoginRequestDto;
import com.sample.cartify.entity.UserEntity;
import com.sample.cartify.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public AuthService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder,JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder= passwordEncoder;
        this.jwtService =jwtService;
    }



    public String login(LoginRequestDto loginRequest) {

    //testing bcryt aise hi
        System.out.println(passwordEncoder.encode("1234"));



        Optional<UserEntity> user =
                userRepository.findByUsername(
                        loginRequest.getUsername());

        if (user.isEmpty()) {
            return "User Not Found";
        }

        UserEntity foundUser = user.get();

      //remoed these two and replaced with // if (foundUser.getPassword()
       //                                   .equals(loginRequest.getPassword())) {
        System.out.println(foundUser.getPassword());
 // thisss (checking hash with stored hash
         if (passwordEncoder.matches(
                loginRequest.getPassword(),
                foundUser.getPassword())) {


            //return "Login Success"; changes this to jwt now
             return jwtService.generateToken(
                     foundUser.getUsername());

        }

        return "Invalid Password";
    }





}