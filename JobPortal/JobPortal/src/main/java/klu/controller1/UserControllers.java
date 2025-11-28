package klu.controller1;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.UsersManager;
import klu.model.Users;
import klu.repository.UsersRepository;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins="http://localhost:6543/")
public class UserControllers {

  @Autowired
  UsersManager UM;
  
  @Autowired
  UsersRepository urepo;
  
  @PostMapping("/signup")
  public String signUp(@RequestBody Users u)
  {
    return UM.addUser(u);
  }
  
  @PostMapping("/signin")
  public String login(@RequestBody Users u)
  {
    return UM.ValidateCredentials(u.getEmail(),u.getPassword());
  }
  @PostMapping("/canceluser")
  public String cancelUser(@RequestBody Users u)
  {
    return UM.removeUser(u);
  }

  @PutMapping("/edit/{email}")
    Users updateUser(@RequestBody Users newUser, @PathVariable String email) {
        return urepo.findById(email)
                .map(user -> {
                    user.setFullname(newUser.getFullname());
                    user.setRole(newUser.getRole());
                    user.setPassword(newUser.getPassword());
                    return urepo.save(user);
                }).orElseThrow(() -> new UserNotFoundException(email));
    }
  
  @GetMapping("/forgotpwd/{email}")
  public String forgotpwd(@PathVariable("email") String emailid) { // here we are considering the email which is received by this "/forgotpwd/{email}" as a parameter to this method called "emailid"
    return UM.recoverPwd(emailid); // here we are calling another method when it is triggered
  }
  
  @SuppressWarnings("serial")
  public class UserNotFoundException extends RuntimeException {
      public UserNotFoundException(String message) {
          super(message);
      }
  }
  @PostMapping("/getFullname")
  public String getFullname(@RequestBody Map<String, String> data)
  {
	  return UM.getFullname(data.get("csrid"));
  }
}