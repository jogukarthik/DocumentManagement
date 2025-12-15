package com.example.DMS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DMS.model.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
}
