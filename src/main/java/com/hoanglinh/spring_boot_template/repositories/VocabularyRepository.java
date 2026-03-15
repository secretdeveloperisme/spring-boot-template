package com.hoanglinh.spring_boot_template.repositories;

import com.hoanglinh.spring_boot_template.models.Vocabulary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface VocabularyRepository extends JpaRepository<Vocabulary, UUID> {
    Optional<Vocabulary> findByWordIgnoreCase(String word);

    boolean existsByWordIgnoreCase(String word);
}
