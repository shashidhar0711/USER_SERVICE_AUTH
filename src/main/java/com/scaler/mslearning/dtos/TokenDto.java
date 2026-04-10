package com.scaler.mslearning.dtos;

import com.scaler.mslearning.models.Token;
import lombok.Data;
import tools.jackson.databind.ser.std.ToEmptyObjectSerializer;

import java.util.Date;

@Data
public class TokenDto {
    private String value;
    private String status;
    private Date expiry;

    public static TokenDto from(Token token) {
        TokenDto tokenDto = new TokenDto();
        tokenDto.setStatus("Successful");
        tokenDto.setValue(token.getValue());
        tokenDto.setExpiry(token.getExpiry());

        return tokenDto;
    }

}
