package com.scaler.mslearning.repository;

import com.scaler.mslearning.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

@Repository
public interface TokenRepo extends JpaRepository<Token, Long> {

    Token save(Token token);

     Optional<Token> findByValue(String token);

     Optional<Token> findByValueAndValidAndExpiryGreaterThan(String value, boolean valid, Date currentTime);
//    Optional<Token> findByValueAndValid(String token, boolean is_valid);
//
//    @Query(value = "SELECT * FROM token WHERE value = :token AND valid = :valid", nativeQuery = true)
//    Optional<Token> findByValueAndValid(@Param("token") String token, @Param("valid") boolean valid);



}
