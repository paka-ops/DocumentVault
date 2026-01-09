package com.example.documentvault.controllers;

import com.example.documentvault.exceptions.SavingFailedException;
import com.example.documentvault.models.Document;
import com.example.documentvault.models.User;
import com.example.documentvault.repositories.DocumentRepository;
import com.example.documentvault.services.DocumentService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/documents")
public class DocumentController {
    private DocumentService documentService;
    public DocumentController(DocumentService documentService){
        this.documentService = documentService;
    }
    @PostMapping
    public String saveDoc(Document document){
        try{
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User user = (User) auth.getPrincipal();
            document.setUser(user);
            documentService.saveDocument(document);
            return "redirect:/user/files";

        }catch(SavingFailedException e){
            return "redirect:/500";
        }
    }

}
