package com.example.hosque.repository;

import com.example.hosque.model.Token;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TokenRepository
extends JpaRepository<Token, Long>
{

Optional<Token> findTopByOrderByTokenNumberDesc();

Token findByTokenNumber(int tokenNumber);


@Query("SELECT t FROM Token t WHERE t.status IS NULL OR LOWER(t.status) <> 'done' " +
	       "ORDER BY CASE WHEN t.priority='CRITICAL' THEN 1 " +
	       "WHEN t.priority='HIGH' THEN 2 " +
	       "WHEN t.priority='NORMAL' THEN 3 ELSE 4 END, t.tokenNumber")
	List<Token> getPendingTokensPriorityWise();

@Query("SELECT t FROM Token t WHERE t.patientId = :patientId AND LOWER(t.status) = 'done' " +
        "ORDER BY t.completedAt DESC, t.tokenNumber DESC")
List<Token> getCompletedTokensByPatientId(Long patientId);

}
