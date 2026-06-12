package com.example.resourcesmongodbback.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class User {

  @Id
  private Long id;

  private String name;

  private String username;

  private String email;

  public User(String name, String username, String email) {
    super();
    this.name = name;
    this.username = username;
    this.email = email;
  }
}
