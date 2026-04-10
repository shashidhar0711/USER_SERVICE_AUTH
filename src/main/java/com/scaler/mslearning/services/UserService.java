package com.scaler.mslearning.services;

import com.scaler.mslearning.models.Token;
import com.scaler.mslearning.models.User;
import com.scaler.mslearning.repository.TokenRepo;
import com.scaler.mslearning.repository.UserRepo;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;

@Service
public class UserService {

    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private UserRepo userRepo;
    private TokenRepo tokenRepo;

    UserService(BCryptPasswordEncoder bCryptPasswordEncoder, UserRepo userRepo, TokenRepo tokenRepo) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepo = userRepo;
        this.tokenRepo = tokenRepo;
    }

    public User singUp(String email, String name, String password) {
        User user = new User();
        user.setEmail(email);
        user.setName(name);
        user.set_verified(false);
        user.setHashedPassword(bCryptPasswordEncoder.encode(password));

        return userRepo.save(user);
    }

    public Token login(String email, String password) {
        // find the user by email

        Optional<User> byEmail = userRepo.findByEmail(email);
        if (byEmail.isEmpty()) {
            throw new RuntimeException("User is not valid");
        }
        User user = byEmail.get();
        // match password with match method
        if (!bCryptPasswordEncoder.matches(password, user.getHashedPassword())) {
            throw new RuntimeException("Invalid pasword...");
        }
        // generate token and save to db
        // TODO: check active token must be 2, validation

        Token token = generateToken(user);
        Token savedToken = tokenRepo.save(token);

        return savedToken;
    }

    private Token generateToken(User user) {
        // set expiry date for token
        LocalDate now = LocalDate.now();
        LocalDate thirtyDaysLater = now.plusDays(30);
        Date expiryDate = Date.from(thirtyDaysLater.atStartOfDay(ZoneId.systemDefault()).toInstant());

        Token token = new Token();
        token.setExpiry(expiryDate);
        token.setUser(user);
        token.setValid(true);
        token.setValue(RandomStringUtils.randomAlphanumeric(128));

        return token;
    }

    public void Logout(String token) {
        // token exist or not
        // update the valid to false

        Optional<Token> byValue = tokenRepo.findByValue(token);
        if(byValue.isEmpty()) {
            throw new RuntimeException("Token value is not available");
        }

        Token t = byValue.get();
        t.setValid(false);

        tokenRepo.save(t);

    }

    public User Validate(String token) {
        // fetch the token
        // validate and later get the user and return it

        Optional<Token> optionalToken = tokenRepo.findByValueAndValidAndExpiryGreaterThan(token, true, new Date());

        if(optionalToken.isEmpty()) {
            throw new RuntimeException("Token is not valid!");
        }
        return optionalToken.get().getUser();
    }
}
