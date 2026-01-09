package com.example.documentvault.services;

import com.example.documentvault.enums.Visibility;
import com.example.documentvault.exceptions.AccessDeniedException;
import com.example.documentvault.exceptions.DocumentNotFoundException;
import com.example.documentvault.exceptions.SavingFailedException;
import com.example.documentvault.exceptions.UserNotFoundException;
import com.example.documentvault.models.Document;
import com.example.documentvault.models.User;
import com.example.documentvault.repositories.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class DocumentService {
    private final DocumentRepository documentRepository;
    public DocumentService(DocumentRepository documentRepository){
        this.documentRepository = documentRepository;
    }
    @Transactional
    public Document saveDocument(Document document)throws SavingFailedException {
        try {
          return  documentRepository.save(document);
        } catch (Exception e) {
            throw new SavingFailedException("an error occur during saving");
        }
    }
    public  List<Document> getDocumentsByUserId(Long userId) {
        return documentRepository.getAllByUserId(userId);
    }

    public String readDocument(Long id) throws DocumentNotFoundException, AccessDeniedException {
        if(documentRepository.existsById(id)) throw new DocumentNotFoundException("document non trouvé");
        Document doc = documentRepository.getById(id);
        if(doc.getVisiblity() == Visibility.PRIVATE || doc.getVisiblity() == Visibility.PROTECTED ) throw new AccessDeniedException("non authorizé");
        return doc.getContent();
    }
    @Transactional
    public Document updateDocument(User user, Document document) throws DocumentNotFoundException,AccessDeniedException{
        if(!documentRepository.existsDocumentByIdAndUserId(document.getId(), user.getId()))throw new DocumentNotFoundException("Document non trouvé");
        return documentRepository.save(document);
    }



}
