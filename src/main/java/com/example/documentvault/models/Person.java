package com.example.documentvault.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Person {
    @Id  @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;
    @NotNull @Size(min = 3,message = "must be more than 3 character" )
    private String fisrtname;
    @NotNull @Size(min = 3,message = "must be more than 3 character" )
    private String secondname;
    @NotNull @NotNull @Size(min = 3,message = "must be more than 3 character" )
    @Column(unique = true)
    private String username;
    @Email
    private String mail;
    @NotNull @Size(min = 4,message = "must be more than 4 character" )
    private String password;

    public Person(String firstname, String secondname, String username ,String mail, String password) {
        this.fisrtname = firstname;
        this.secondname = secondname;
        this.mail = mail;
        this.username = username;
        this.password = password;
    }

    public String getInformation(){
        return " name : " + this.id + " \n firstName : " + this.fisrtname +
                "\n secondName : " + this.mail + " password : " +  this.password;
    }

}
