package com.ridego.controller;
import com.ridego.dto.AuthDtos.*; import com.ridego.service.*; import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService auth; private final CurrentUser current;
 public AuthController(AuthService a,CurrentUser c){auth=a;current=c;}
 @PostMapping("/register") public AuthResponse register(@Valid @RequestBody RegisterRequest r){return auth.register(r);}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest r){return auth.login(r);}
 @GetMapping("/me") public Object me(){var u=current.get();return java.util.Map.of("id",u.getId(),"name",u.getName(),"email",u.getEmail(),"role",u.getRole().name());}
}
