
package com.app.controller;
import com.app.dto.*;
import com.app.model.User;
import com.app.repository.UserRepository;
import com.app.security.JwtService;
import com.app.service.RefreshTokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/auth")
public class AuthController {
 private final UserRepository users;
 private final JwtService jwt;
 private final PasswordEncoder encoder;
 private final RefreshTokenService refresh;
 public AuthController(UserRepository users, JwtService jwt, PasswordEncoder encoder, RefreshTokenService refresh){
  this.users=users; this.jwt=jwt; this.encoder=encoder; this.refresh=refresh;}
 @PostMapping("/register") public Map<String,String> register(@RequestBody RegisterRequest r){
  User u=new User(); u.setUsername(r.username); u.setPassword(encoder.encode(r.password)); u.setRoles("USER"); users.save(u);
  return Map.of("status","registered");
 }
 @PostMapping("/login") public AuthResponse login(@RequestBody LoginRequest r){
  var u=users.findByUsername(r.username).orElseThrow();
  if(!encoder.matches(r.password,u.getPassword())) throw new RuntimeException("Invalid");
  String access=jwt.generateToken(u.getUsername());
  var ref=refresh.create(u.getUsername());
  return new AuthResponse(access, ref.getTokenId());
 }
 @PostMapping("/refresh") public AuthResponse refresh(@RequestBody Map<String,String> body){
  String refId=body.get("refresh");
  String user=users.findByUsername(body.getOrDefault("username","user")).get().getUsername();
  return new AuthResponse(jwt.generateToken(user), refId);
 }
}
