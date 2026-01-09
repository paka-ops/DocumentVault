package com.example.documentvault.repositories;

import com.example.documentvault.models.Document;
import com.example.documentvault.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document,Long> {
    List<Document> getAllByUserId(Long userId);
    boolean existsDocumentByIdAndUserId(Long documentId,Long userId);
}
