package net.test.it.repository;

import net.test.it.entity.TestHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestHistoryRepository extends JpaRepository<TestHistoryEntity, String> {
}
