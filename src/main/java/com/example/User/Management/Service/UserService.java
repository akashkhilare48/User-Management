package com.example.User.Management.Service;

import com.example.User.Management.Dto.QuoteResponseDTO;
import com.example.User.Management.Dto.ResetPwdDTO;
import com.example.User.Management.Dto.UserDTO;
import jakarta.mail.MessagingException;

import java.util.Map;

public interface UserService {

    public UserDTO login(String email,String pwd);

    public Map<Integer,String> getCounties();

    Map<Integer, String> getCountries();

    public Map<Integer,String> getStates(Integer CountryId);

    public Map<Integer ,String> getCities(Integer stateId);

    public Boolean isEmailUnique(String email);

    public boolean register(UserDTO userDto) throws MessagingException;

    public boolean resetPwd(ResetPwdDTO resetPwdDto);

    public QuoteResponseDTO getQuotation();
}
