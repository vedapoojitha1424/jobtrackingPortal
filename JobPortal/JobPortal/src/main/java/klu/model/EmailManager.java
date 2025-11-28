package klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailManager {

  @Autowired
  JavaMailSender JM;
  public String send_email(String toemail,String sub,String msg)
  {
    try {
      SimpleMailMessage Mailmsg=new SimpleMailMessage();
      Mailmsg.setFrom("pangulurimounica@gmail.com");
      Mailmsg.setTo(toemail);
      Mailmsg.setSubject(sub);
      Mailmsg.setText(msg);
      JM.send(Mailmsg);
      
      return "200: Password sent to your mail"+msg;
        
      
    }catch (Exception e) {
      // TODO: handle exception
      return "401:"+e.getMessage();
    }
  }
  
}