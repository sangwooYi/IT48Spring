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
@Table(name="answer")
@EntityListeners(value = { AuditingEntityListener.class})
public class AnswerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_no")
    private Integer testNo;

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

    @CreatedDate
    @Column(name="create_date") // 최초 저장 후 수정 불가
    private LocalDateTime createDate;
}
