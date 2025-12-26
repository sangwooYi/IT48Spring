package net.test.it.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.test.it.dto.TestHistoryDto;
import net.test.it.entity.AnswerEntity;
import net.test.it.entity.TestHistoryEntity;
import net.test.it.repository.AnswerRepository;
import net.test.it.repository.TestHistoryRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class TestHistoryService {

    private final AnswerRepository answerRepository;
    private final TestHistoryRepository testHistoryRepository;


    public TestHistoryDto saveTestHistory(TestHistoryDto testHistoryDto) throws Exception {

        // 이미 존재
        if (isExist(testHistoryDto.getMailAddress())) {
            throw new Exception("이미 아이디가 존재합니다.");
        }
        Integer score = this.checkScore(testHistoryDto);
        Integer isPass = 0;

        if (score > 60) {
            isPass = 1;
        }

        TestHistoryEntity testHistoryEntity = TestHistoryEntity.builder()
                .userName(testHistoryDto.getUserName())
                .mailAddress(testHistoryDto.getMailAddress())
                .password(testHistoryDto.getPassword())
                .answerOne(testHistoryDto.getAnswerOne())
                .answerTwo(testHistoryDto.getAnswerTwo())
                .answerThree(testHistoryDto.getAnswerThree())
                .answerFour(testHistoryDto.getAnswerFour())
                .answerFive(testHistoryDto.getAnswerFive())
                .score(score)
                .isPass(isPass)
                .build();
        TestHistoryEntity result = testHistoryRepository.save(testHistoryEntity);

        return this.convertEntityToDto(result);
    }

    public Integer checkScore(TestHistoryDto testHistoryDto) {

        Integer finalScore = 0;

        AnswerEntity answerEntity = answerRepository.findById(1).orElse(null);

        if (answerEntity != null) {

            if (answerEntity.getAnswerOne() == testHistoryDto.getAnswerOne()) {
                finalScore += 20;
            }
            if (answerEntity.getAnswerTwo() == testHistoryDto.getAnswerTwo()) {
                finalScore += 20;
            }
            if (answerEntity.getAnswerThree() == testHistoryDto.getAnswerThree()) {
                finalScore += 20;
            }
            if (answerEntity.getAnswerFour().equals(testHistoryDto.getAnswerFour())) {
                finalScore += 20;
            }

            if (answerEntity.getAnswerFive().equals(testHistoryDto.getAnswerFive())) {
                finalScore += 20;
            }
        }
        return finalScore;
    }

    public void removeTestHistory(String mailAddress) {

        TestHistoryEntity testHistoryEntity = testHistoryRepository.findById(mailAddress).orElse(null);

        if (testHistoryEntity != null) {
            testHistoryRepository.delete(testHistoryEntity);
        }
    }

    public List<TestHistoryDto> findAll(String sortCategory) {

        List<TestHistoryEntity> testHistoryEntityList = null;

        switch (sortCategory) {
            case "date":  testHistoryEntityList = testHistoryRepository.findAll(Sort.by("testDate").ascending());
                            break;
            case "name": testHistoryEntityList = testHistoryRepository.findAll(Sort.by("userName").ascending());
                            break;
            case "score": testHistoryEntityList = testHistoryRepository.findAll(Sort.by("score").descending());
                            break;
            default: testHistoryEntityList = testHistoryRepository.findAll();
        }

        List<TestHistoryDto> testHistoryDtoList = new ArrayList<>();

        testHistoryEntityList.forEach(entity -> testHistoryDtoList.add(this.convertEntityToDto(entity)));

        return testHistoryDtoList;
    }

    public boolean isExist(String mailAddress) {

        TestHistoryDto testHistoryDto = this.findByMailAddress(mailAddress);

        return testHistoryDto != null ? true : false;
    }

    public TestHistoryDto findByMailAddress(String mailAddress) {

        TestHistoryEntity testHistoryEntity = testHistoryRepository.findById(mailAddress).orElse(null);
        TestHistoryDto testHistoryDto = null;
        if (testHistoryEntity != null) {
            testHistoryDto = this.convertEntityToDto(testHistoryEntity);
        }

        return testHistoryDto;
    }


    public TestHistoryDto convertEntityToDto(TestHistoryEntity testHistoryEntity) {

        TestHistoryDto testHistoryDto = new TestHistoryDto();

        if (!ObjectUtils.isEmpty(testHistoryEntity.getUserName())) {
            testHistoryDto.setUserName(testHistoryEntity.getUserName());
        }
        if (!ObjectUtils.isEmpty(testHistoryEntity.getMailAddress())) {
            testHistoryDto.setMailAddress(testHistoryEntity.getMailAddress());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getPassword())) {
            testHistoryDto.setPassword(testHistoryEntity.getPassword());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getAnswerOne())) {
            testHistoryDto.setAnswerOne(testHistoryEntity.getAnswerOne());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getAnswerTwo())) {
            testHistoryDto.setAnswerTwo(testHistoryEntity.getAnswerTwo());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getAnswerThree())) {
            testHistoryDto.setAnswerThree(testHistoryEntity.getAnswerThree());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getAnswerFour())) {
            testHistoryDto.setAnswerFour(testHistoryEntity.getAnswerFour());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getAnswerFive())) {
            testHistoryDto.setAnswerFive(testHistoryEntity.getAnswerFive());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getScore())) {
            testHistoryDto.setScore(testHistoryEntity.getScore());
        }

        if (!ObjectUtils.isEmpty(testHistoryEntity.getIsPass())) {
            testHistoryDto.setIsPass(testHistoryEntity.getIsPass());
        }
        if (!ObjectUtils.isEmpty(testHistoryEntity.getTestDate())) {
            testHistoryDto.setTestDate(testHistoryEntity.getTestDate());
        }
        return testHistoryDto;
    }
}
