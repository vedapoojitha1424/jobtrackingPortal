package klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import klu.repository.UsersRepository;

@Service
public class UsersManager {
  @Autowired
  UsersRepository UR;
  
  @Autowired
  EmailManager MS;
  
  @Autowired
  JWTManager JWTM;
  
  public String addUser(Users user) {
    if(UR.validateEmail(user.getEmail()) > 0)
      return "401:Email Already Exist";
    
    UR.save(user);
    return "200:User Registered Successfully";
    
  }
  
  // this method is used for recovery of the password of an email
  public String recoverPwd(String email) {
    Users U=UR.findById(email).get(); // it will retrieves the entire row based on the emailid entered
    String msg=String.format("Dear %s \n\n Your password is: %s ",U.getFullname(),U.getPassword()); // this will prints the text in the user screen showing about their email and password
    return MS.send_email(U.getEmail(),"JobPortal Recovery Email", msg);
  }
  
  public String ValidateCredentials(String email,String password)
  {
  if(UR.validateLogin(email, password)>0)
  {
    String token=JWTM.generateToken(email);
    return "200: "+ token;
  }
  return "401: Invalid Credentials";
    
  }

  
  public String removeUser(Users user) {
    if(UR.validateEmail(user.getEmail()) == 0)
      return "No User Found...";
    UR.delete(user);
    return "User Removed Successfully";
  }
  
  public String getFullname(String token)
  {
	  String email = JWTM.validateToken(token);
	  if(email.compareTo("401") == 0)
		  return "401: Token Expired!";
	  Users U = UR.findById(email).get();
	  return U.getFullname();
	  
  }
  

  
  
}