
package com.app.security;
import com.app.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.*;
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
 private final UserRepository repo;
 public UserDetailsServiceImpl(UserRepository repo){this.repo=repo;}
 @Override public UserDetails loadUserByUsername(String username){
  var u=repo.findByUsername(username).orElseThrow();
  return org.springframework.security.core.userdetails.User
   .withUsername(u.getUsername()).password(u.getPassword()).roles(u.getRoles()).build();}
}
