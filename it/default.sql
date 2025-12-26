
CREATE TABLE answer (
                        test_no INT AUTO_INCREMENT PRIMARY KEY,
                        answer_one INT NOT NULL ,
                        answer_two INT NOT NULL ,
                        answer_three INT NOT NULL ,
                        answer_four VARCHAR(30) NOT NULL,
                        answer_five varchar(30) NOT NULL,
                        create_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE test_history (
                              mail_address VARCHAR(200) PRIMARY KEY ,
                              user_name VARCHAR(200) NOT NULL,
                              password VARCHAR(200) NOT NULL,
                              answer_one INT NOT NULL ,
                              answer_two INT NOT NULL ,
                              answer_three INT NOT NULL ,
                              answer_four VARCHAR(30) NOT NULL,
                              answer_five varchar(30) NOT NULL,
                              score INT NOT NULL,
                              is_pass INT NOT NULL,
                              test_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- 사전 입력용 데이터
INSERT INTO test_history (mail_address, user_name, password, answer_one, answer_two, answer_three, answer_four, answer_five, score, is_pass)
VALUES
    ('alice@example.com', '김철수', 'pass1234', 2, 3, 1, 'extends', 'try', 100, 1),
    ('bob@example.com', '이영희', 'pwd5678', 2, 3, 1, 'extends', 'catch', 80, 1),
    ('charlie@example.com', '박지민', 'p@ssword', 2, 3, 1, 'implements', 'finally', 60, 0),
    ('david@example.com', '최도윤', 'davy99', 2, 3, 5, 'interface', 'throws', 40, 0),
    ('eve@example.com', '정예은', 'eve_0412', 4, 1, 2, 'extends', 'if', 20, 0);


select *
from answer;

select *
from test_history;