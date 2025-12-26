package net.test.it.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TestHistoryDto {

    private String mailAddress;
    private String userName;
    private String password;
    private Integer answerOne;
    private Integer answerTwo;
    private Integer answerThree;
    private String answerFour;
    private String answerFive;
    private Integer score;
    private Integer isPass;
    private LocalDateTime testDate;

}
