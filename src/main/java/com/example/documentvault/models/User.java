package com.example.documentvault.models;

import com.example.documentvault.enums.Authorization;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "app_user")
public class User  extends Person implements UserDetails  {
    private String proffession;
    @OneToMany(mappedBy = "user" ,cascade = CascadeType.ALL)
    private List<Document> documents = new ArrayList<>();
    @Transient
    private List<Authorization> authorizations = new ArrayList<>();
    public User(String firstName,String secondName,String username,String mail,
                String password,String proffesion,List<Document> documents){
        super(firstName,secondName,username,mail,password);
        this.documents = documents;
        this.proffession = proffesion;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>() ;
        for(Authorization auth : Authorization.values()){
            authorities.add(new SimpleGrantedAuthority("ROLE_"+auth));
        }
        return authorities;
    }


    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
