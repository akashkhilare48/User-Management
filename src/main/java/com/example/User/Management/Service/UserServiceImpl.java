package com.example.User.Management.Service;

import com.example.User.Management.Dto.QuoteResponseDTO;
import com.example.User.Management.Dto.ResetPwdDTO;
import com.example.User.Management.Dto.UserDTO;
import com.example.User.Management.Entity.CityEntity;
import com.example.User.Management.Entity.CountryEntity;
import com.example.User.Management.Entity.StateEntity;
import com.example.User.Management.Entity.UserEntity;
import com.example.User.Management.Repo.CityRepo;
import com.example.User.Management.Repo.CountryRepo;
import com.example.User.Management.Repo.StateRepo;
import com.example.User.Management.Repo.UserRepo;
import jakarta.mail.MessagingException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private CountryRepo countryRepo;

    @Autowired
    private StateRepo stateRepo;

    @Autowired
    private CityRepo cityRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private EmailService emailService;

    @Override
    public UserDTO login(String email, String pwd) {

        UserEntity entity = userRepo.findByEmailAndPwd(email, pwd);

        if (entity != null) {
            UserDTO dto = new UserDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }

        return null;
    }

    @Override
    public Map<Integer, String> getCounties() {

        List<CountryEntity> list = countryRepo.findAll();

        Map<Integer, String> countryMap = new HashMap<>();

        list.forEach(country -> {
            countryMap.put(country.getCountryId(), country.getCountryName());
        });

        return countryMap;
    }

    @Override
    public Map<Integer, String> getCountries() {

        List<CountryEntity> list = countryRepo.findAll();

        Map<Integer, String> countryMap = new HashMap<>();

        list.forEach(country -> {
            countryMap.put(country.getCountryId(), country.getCountryName());
        });

        return countryMap;
    }

    @Override
    public Map<Integer, String> getStates(Integer countryId) {

        List<StateEntity> list = stateRepo.findByCountryCountryId(countryId);

        Map<Integer, String> statesMap = new HashMap<>();

        list.forEach(state -> {
            statesMap.put(state.getStateId(), state.getStateName());
        });

        return statesMap;
    }

    @Override
    public Map<Integer, String> getCities(Integer stateId) {

        List<CityEntity> list = cityRepo.findByStateStateId(stateId);

        Map<Integer, String> cityMap = new HashMap<>();

        list.forEach(city -> {
            cityMap.put(city.getCityId(), city.getCityName());
        });

        return cityMap;
    }

    @Override
    public Boolean isEmailUnique(String email) {
        return null == userRepo.findByEmail(email);
    }

    @Override
    public boolean register(UserDTO userDto) throws MessagingException {

        String randomPwd = getRandomPwd();
        userDto.setPwd(randomPwd);
        userDto.setPwdUpdated("NO");

        UserEntity entity = new UserEntity();
        BeanUtils.copyProperties(userDto, entity);

        CountryEntity country = countryRepo.findById(userDto.getCountryId()).get();
        entity.setCountry(country);

        StateEntity state = stateRepo.findById(userDto.getStateId()).get();
        entity.setState(state);

        CityEntity city = cityRepo.findById(userDto.getCityId()).get();
        entity.setCity(city);

        UserEntity savedUser = userRepo.save(entity);

        if (savedUser != null) {
            String subject = "Your Registration Success";
            String body = "Your Account Login Pwd : " + randomPwd;
            return emailService.sendEmail(userDto.getEmail(), subject, body);
        }

        return false;
    }

    @Override
    public boolean resetPwd(ResetPwdDTO resetPwdDto) {

        UserEntity entity = userRepo.findByEmail(resetPwdDto.getEmail());

        entity.setPwd(resetPwdDto.getNewPwd());
        entity.setPwdUpdated("YES");

        UserEntity save = userRepo.save(entity);

        return save != null;
    }

    @Override
    public QuoteResponseDTO getQuotation() {

        String apiUrl = "https://dummyjson.com/quotes/random";

        RestTemplate rt = new RestTemplate();

        ResponseEntity<QuoteResponseDTO> forEntity = rt.getForEntity(apiUrl, QuoteResponseDTO.class);

        return forEntity.getBody();
    }

    private String getRandomPwd() {

        String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";

        StringBuilder pwd = new StringBuilder();

        Random rnd = new Random();

        while (pwd.length() < 5) { // length of the random string.
            int index = (int) (rnd.nextFloat() * SALTCHARS.length());
            pwd.append(SALTCHARS.charAt(index));
        }

        return pwd.toString();
    }

}
