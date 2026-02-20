
package com.app.service;
import com.app.repository.RefreshTokenRepository;
import com.app.model.RefreshToken;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;
@Service
public class RefreshTokenService {
 private final RefreshTokenRepository repo;
 public RefreshTokenService(RefreshTokenRepository repo){this.repo=repo;}
 public RefreshToken create(String username){
  RefreshToken r=new RefreshToken();
  r.setUsername(username);
  r.setTokenId(UUID.randomUUID().toString());
  r.setExpiresAt(Instant.now().plusSeconds(604800));
  r.setRevoked(false);
  return repo.save(r);
 }
}
