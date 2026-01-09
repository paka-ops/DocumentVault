package com.example.documentvault.repositories;

import com.example.documentvault.models.Document;
import com.example.documentvault.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepostory extends JpaRepository<User,Long> {
    User findUserByUsername(String username);


}
