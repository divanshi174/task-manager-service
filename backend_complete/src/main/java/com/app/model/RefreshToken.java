
package com.app.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class RefreshToken {
 @Id @GeneratedValue private Long id;
 private String tokenId;
 private String username;
 private Instant expiresAt;
 private boolean revoked;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getTokenId(){return tokenId;} public void setTokenId(String t){this.tokenId=t;}
 public String getUsername(){return username;} public void setUsername(String u){this.username=u;}
 public Instant getExpiresAt(){return expiresAt;} public void setExpiresAt(Instant e){this.expiresAt=e;}
 public boolean isRevoked(){return revoked;} public void setRevoked(boolean r){this.revoked=r;}
}
