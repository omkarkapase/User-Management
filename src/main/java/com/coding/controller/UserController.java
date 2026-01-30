package com.coding.controller;

import com.coding.dto.*;
import com.coding.entity.CountryEntity;
import com.coding.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/countries")
    public ResponseEntity<List<CountryDto>> getCountries(){
        List<CountryDto> countries = userService.getCountries();
        return new ResponseEntity<>(countries, HttpStatus.OK);
    }

    @GetMapping("/states/{countryId}")
    public ResponseEntity<List<StateDto>> getStates(@PathVariable Long countryId){
        List<StateDto> states = userService.getStates(countryId);
        return new ResponseEntity<>(states, HttpStatus.OK);
    }

    @GetMapping("/cities/{stateId}")
    public ResponseEntity<List<CityDto>> getCities(@PathVariable Long stateId){
        List<CityDto> cities = userService.getCities(stateId);
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

    @GetMapping("/check-email/{email}")
    public ResponseEntity<String> isEmailUnique(@PathVariable  String email){
        boolean emailUnique = userService.isEmailUnique(email);
        if(emailUnique){
            return new ResponseEntity<>("Unique", HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Duplicate", HttpStatus.OK);
        }
    }

    @PostMapping("/user")
    public ResponseEntity<String> register(@RequestBody UserDto userDto){
        boolean register = userService.register(userDto);
        if(register){
            return new ResponseEntity<>("Registration Success", HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Registration failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDto userDto){
        UserDto user = userService.login(userDto.getEmail(), userDto.getPwd());
        if(user!=null){
            return ResponseEntity.ok(user);
        }
        else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
        }
    }

    @PostMapping("/reset-pwd")
    public ResponseEntity<String> resetPwd(@RequestBody ResetPwdDto resetPwdDto){
        boolean b = userService.resetPwd(resetPwdDto);
        if(b){
            return new ResponseEntity<>("Password has been changed", HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Failed to update the password", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/quote")
    public ResponseEntity<QuoteApiResponseDto> getQuote(){
        QuoteApiResponseDto quote = userService.getQuote();
        return new ResponseEntity<>(quote, HttpStatus.OK);
    }
}
