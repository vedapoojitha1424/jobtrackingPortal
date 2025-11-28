package klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import klu.model.Users;
@Repository
public interface UsersRepository extends JpaRepository<Users, String> {
//validation for existed user
  @Query("select count(u) from Users u where u.email=:email")
  public int validateEmail(@Param("email") String email);
  
  @Query("select count(u) from Users u where u.email=:email and u.Password=:password")
  public int validateLogin(@Param("email") String email,@Param("password") String password);
}