package otp_generator.otp_generator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import otp_generator.otp_generator.request.UserRequest;
import otp_generator.otp_generator.service.UserService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {


    @Autowired
    private  UserService userService;

    @PostMapping("/generate-otp")
    public  String generateOtp(@RequestBody UserRequest request)
    {
        return  userService.register(request);
    }

}
