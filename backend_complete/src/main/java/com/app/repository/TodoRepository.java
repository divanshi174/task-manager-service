
package com.app.repository;
import com.app.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface TodoRepository extends JpaRepository<Todo,Long>{
 List<Todo> findByOwner(String owner);
}
