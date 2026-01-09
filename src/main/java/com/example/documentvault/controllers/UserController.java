package com.example.documentvault.controllers;

import com.example.documentvault.enums.Visibility;
import com.example.documentvault.models.Document;
import com.example.documentvault.models.User;
import com.example.documentvault.repositories.UserRepostory;
import com.example.documentvault.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/user")
@SessionAttributes("user")
public class UserController {
    private final UserService userService;
    private final UserRepostory userRepostory;

    public UserController(UserService userService, UserRepostory userRepostory){
        this.userService = userService;
        this.userRepostory =  userRepostory;
    }
    private Map<Visibility,List<Document>> sortDocumentByVisibility(List<Document> documents){
        Map<Visibility,List<Document>> myMap = new EnumMap<>(Visibility.class);
        for(Visibility visibility : Visibility.values()){
            myMap.put(visibility,new ArrayList<>());
        }
        documents.forEach(doc ->{
            myMap.get(doc.getVisiblity()).add(doc);
        });
        return myMap;
    }

    @GetMapping("/files")
    public String getAllDocument(Model model){
        Authentication auth  =  SecurityContextHolder.getContext().getAuthentication();
        User user = (User) auth.getPrincipal();

        List<Document> documents = new ArrayList<>();
        try{
            List<Document> docs = userService.getAllUserDocuments(user);
            Map<Visibility,List<Document>> docsByVisibility = sortDocumentByVisibility(docs);
            docsByVisibility.keySet().forEach(visibility -> {
                model.addAttribute(String.valueOf(visibility).toLowerCase(),docsByVisibility.get(visibility));
            });
            return "files";
        }catch (Exception e){
            return "redirect:/500";
        }
    }
    @ModelAttribute("document")
    public Document getDocument(){
        return new Document();
    }
    @ModelAttribute
    public void visibility(Model model){
        for(Visibility vs : Visibility.values()){
            model.addAttribute(String.valueOf(vs),vs);
        }
    }

    @GetMapping("/files/form")
    public String getUserForm(){
        return "addDocument";
    }



}
