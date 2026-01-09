package com.example.documentvault.services;

import com.example.documentvault.enums.Authorization;
import com.example.documentvault.enums.Visibility;
import com.example.documentvault.exceptions.AccessDeniedException;
import com.example.documentvault.exceptions.DocumentNotFoundException;
import com.example.documentvault.exceptions.UserNotFoundException;
import com.example.documentvault.models.Document;
import com.example.documentvault.models.User;
import com.example.documentvault.repositories.DocumentRepository;
import com.example.documentvault.repositories.UserRepostory;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Component
public class UserService {
    private UserRepostory userRepository;
    private DocumentService documentService;
    public UserService(UserRepostory userRepository,DocumentService documentService){
        this.userRepository = userRepository;
        this.documentService = documentService;
    }
    //Methode for encode user password before saving into the database
    public User saveUser(User user, PasswordEncoder encoder) throws Exception {

        User newUser = new User(user.getFisrtname(),user.getSecondname(),user.getUsername(),
                user.getMail(),encoder.encode(user.getPassword()),
                user.getProffession(),user.getDocuments());
        User saveUser = userRepository.save(newUser);
        System.out.println(saveUser.getUsername());
        if(saveUser == null) throw new Exception();
        return saveUser;
    }
    @Transactional
    public List<Document> addDocument(Document document,User user) {
        if(user.getDocuments() == null) user.setDocuments(new ArrayList<>());
        document.setUser(user);

        user.getDocuments().add(document);
        return userRepository.save(user).getDocuments();
    }
   /* @Transactional
    public Document changeDocumentVisibility(User user,Document document, Visibility visibility) throws DocumentNotFoundException,AccessDeniedException {
        if(!document.getUser().getId().equals(user.getId())) throw new AccessDeniedException("Acces refuser ");
        if(!documentRepository.existsDocumentByIdAndUserId(document.getId(),user.getId())) throw new DocumentNotFoundException("Document non trouvé") ;
        document.setVisiblity(visibility);
        return documentRepository.save(document);
    }

    */



    public List<Document> getAllUserDocuments(User user) throws Exception{
        if(!userRepository.existsById(user.getId())) throw new UserNotFoundException("user not found");
        return documentService.getDocumentsByUserId(user.getId());
    }

}
