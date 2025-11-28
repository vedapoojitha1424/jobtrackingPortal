package klu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class Users {
  @Column(name="fullname")
  String fullname;
  @Id
  String email;
  String role;
  String Password;
  public String getFullname() {
    return fullname;
  }
  public void setFullname(String username) {
    this.fullname = username;
  }
  public String getEmail() {
    return email;
  }
  public void setEmail(String email) {
    this.email = email;
  }
  public String getRole() {
    return role;
  }
  public void setRole(String role) {
    this.role = role;
  }
  public String getPassword() {
    return Password;
  }
  public void setPassword(String password) {
    Password = password;
  }
  @Override
  public String toString() {
    return "Users [username=" + fullname + ", email=" + email + ", role=" + role + ", Password=" + Password + "]";
  }
  
}