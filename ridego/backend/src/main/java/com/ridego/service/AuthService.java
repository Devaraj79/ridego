package com.ridego.service;
import com.ridego.dto.AuthDtos.*; import com.ridego.model.*; import com.ridego.repository.UserRepository; import com.ridego.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthService(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public AuthResponse register(RegisterRequest r){
  if(users.existsByEmail(r.email().toLowerCase()))throw new IllegalArgumentException("Email already registered");
  Role role;
  try { role = r.role()==null ? Role.PASSENGER : Role.valueOf(r.role().toUpperCase()); }
  catch(Exception e) { throw new IllegalArgumentException("Account type must be PASSENGER or DRIVER"); }
  if(role==Role.ADMIN)throw new IllegalArgumentException("Admin accounts can only be created by an existing administrator");
  User u=users.save(new User(r.name(),r.email().toLowerCase(),encoder.encode(r.password()),r.phone(),role));
  return response(u);
 }
 public AuthResponse login(LoginRequest r){
  User u=users.findByEmail(r.email().toLowerCase()).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
  if(!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");
  return response(u);
 }
 public AuthResponse response(User u){return new AuthResponse(jwt.generate(u.getEmail()),u.getId(),u.getName(),u.getEmail(),u.getRole().name());}
}
