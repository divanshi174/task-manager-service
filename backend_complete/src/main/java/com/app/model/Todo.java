
package com.app.model;
import jakarta.persistence.*;
@Entity
public class Todo {
 @Id @GeneratedValue private Long id;
 private String title;
 private boolean completed;
 private String owner;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
 public boolean isCompleted(){return completed;} public void setCompleted(boolean c){this.completed=c;}
 public String getOwner(){return owner;} public void setOwner(String o){this.owner=o;}
}
