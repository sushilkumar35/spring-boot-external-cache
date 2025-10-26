package com.example.external.cache.registry;

import com.example.external.cache.entity.BookDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRegistrationRepository extends JpaRepository<BookDetails, Integer> {
}
