package com.example.documentvault.models;

import com.example.documentvault.enums.Visibility;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.util.Date;

@Entity
@Getter
@AllArgsConstructor @NoArgsConstructor
@Setter
public class Document {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String content;
    @Column(name="data",columnDefinition = "BYTEA")
    @Basic(fetch =FetchType.LAZY )
    private byte[] data;
    private Visibility visiblity;
    private String password;
    @CreatedDate
    private Date createdAt;
    @ManyToOne(fetch = FetchType.LAZY)
    private User user;


}
