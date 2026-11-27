package com.ridego.model;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false, unique=true) private String email;
 @JsonIgnore @Column(nullable=false) private String password;
 @Column(unique=true) private String phone;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role=Role.PASSENGER;
 private LocalDateTime createdAt=LocalDateTime.now();
 public User() {}
 public User(String name,String email,String password,String phone,Role role){this.name=name;this.email=email;this.password=password;this.phone=phone;this.role=role;}
 public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;}
 public String getPassword(){return password;} public String getPhone(){return phone;} public Role getRole(){return role;}
 public LocalDateTime getCreatedAt(){return createdAt;}
 public void setName(String v){name=v;} public void setPhone(String v){phone=v;} public void setRole(Role v){role=v;}
}
