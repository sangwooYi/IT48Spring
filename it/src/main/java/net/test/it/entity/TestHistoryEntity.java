package net.test.it.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="test_history")
@EntityListeners(value = { AuditingEntityListener.class})
public class TestHistoryEntity {

    @Id
    @Column(name="mail_address", nullable = false)
    private String mailAddress;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(nullable = false)
    private String password;

    @Column(name = "answer_one", nullable = false)
    private Integer answerOne;

    @Column(name = "answer_two", nullable = false)
    private Integer answerTwo;

    @Column(name = "answer_three", nullable = false)
    private Integer answerThree;

    @Column(name = "answer_four", nullable = false)
    private String answerFour;

    @Column(name = "answer_five", nullable = false)
    private String answerFive;

    @Column(nullable = false)
    private Integer score;

    @Column(name = "is_pass", nullable = false)
    private Integer isPass;

    @CreatedDate
    @Column(name="test_date") // 최초 저장 후 수정 불가
    private LocalDateTime testDate;
}
