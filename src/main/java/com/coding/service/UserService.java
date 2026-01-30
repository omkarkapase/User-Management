package com.coding.service;

import com.coding.dto.*;

import java.util.List;

public interface UserService {

    public List<CountryDto> getCountries();

    public List<StateDto> getStates(Long countryId);

    public List<CityDto> getCities(Long stateId);

    public boolean isEmailUnique(String email);

    public boolean register(UserDto userDto);

    public UserDto login(String email, String pwd);

    public boolean resetPwd(ResetPwdDto resetPwdDto);

    public QuoteApiResponseDto getQuote();

}
