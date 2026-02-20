
package com.app.repository;
import com.app.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long>{
 Optional<RefreshToken> findByTokenId(String tokenId);
 void deleteByUsername(String username);
}
