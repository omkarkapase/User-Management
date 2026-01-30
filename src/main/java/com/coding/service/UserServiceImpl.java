package com.coding.service;

import com.coding.dto.*;
import com.coding.entity.CityEntity;
import com.coding.entity.CountryEntity;
import com.coding.entity.StateEntity;
import com.coding.entity.UserEntity;
import com.coding.repo.CityRepo;
import com.coding.repo.CountryRepo;
import com.coding.repo.StateRepo;
import com.coding.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final CountryRepo countryRepo;

    private final StateRepo stateRepo;

    private final CityRepo cityRepo;

    private final UserRepo userRepo;

    private final ModelMapper mapper;

    private final EmailService emailService;

    @Override
    public List<CountryDto> getCountries() {

        List<CountryEntity> countries = countryRepo.findAll();

        return countries
                .stream()
                .map(country -> mapper.map(country, CountryDto.class))
                .toList();
    }

    @Override
    public List<StateDto> getStates(Long countryId) {

        List<StateEntity> states = stateRepo.findByCountryCountryId(countryId);

        return states
                .stream()
                .map(state -> mapper.map(state, StateDto.class))
                .toList();
    }

    @Override
    public List<CityDto> getCities(Long stateId) {

        List<CityEntity> cities = cityRepo.findByStateStateId(stateId);

        return cities
                .stream()
                .map(city -> mapper.map(city, CityDto.class))
                .toList();
    }

    @Override
    public boolean isEmailUnique(String email) {
         return !userRepo.existsByEmail(email);
    }

    @Override
    public boolean register(UserDto userDto) {

        UserEntity userEntity = mapper.map(userDto, UserEntity.class);

        String randomPwd = generateRandomPwd(5);

        userEntity.setPwd(randomPwd);
        userEntity.setPwdUpdated("NO");

        CountryEntity countryEntity = countryRepo.findById(userDto.getCountryId()).orElseThrow();
        StateEntity stateEntity = stateRepo.findById(userDto.getStateId()).orElseThrow();
        CityEntity cityEntity = cityRepo.findById(userDto.getCityId()).orElseThrow();

        userEntity.setCountry(countryEntity);
        userEntity.setState(stateEntity);
        userEntity.setCity(cityEntity);

        UserEntity savedUser = userRepo.save(userEntity);

        if(savedUser.getUserId()!=null){
            String subject = "Your account is created";
            String body = "<h1> Your temporary login password is : </h1>" + randomPwd;
            emailService.sendEmail(subject, body, userDto.getEmail());

            return true;
        }

        return false;
    }

    private String generateRandomPwd(int pwdLength){

        Random random = new Random();

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";

        StringBuffer buffer = new StringBuffer(pwdLength);
        
        for(int i=0; i<pwdLength; i++)
        {
            int randomIndex = random.nextInt(chars.length());
            char charAt = chars.charAt(randomIndex);
            buffer.append(charAt);
        }

        return buffer.toString();
    }

    @Override
    public UserDto login(String email, String pwd) {

        UserEntity userEntity = userRepo.findByEmailAndPwd(email, pwd);
        if(userEntity.getUserId()!=null){
            return mapper.map(userEntity, UserDto.class);
        }

        return null;
    }

    @Override
    public boolean resetPwd(ResetPwdDto resetPwdDto) {

        UserEntity userEntity = userRepo.findByEmail(resetPwdDto.getEmail());
        if(userEntity!=null){
            userEntity.setPwd(resetPwdDto.getNewPwd());
            userEntity.setPwdUpdated("YES");

            userRepo.save(userEntity);

            return true;
        }

        return false;
    }

    @Override
    public QuoteApiResponseDto getQuote() {
        // Api Integration
        String apiUrl = "https://dummyjson.com/quotes/random"; // Third Party URL

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<QuoteApiResponseDto> forEntity = restTemplate.getForEntity(apiUrl, QuoteApiResponseDto.class);

        return forEntity.getBody();
    }
}
