
package bus_ssytem_management.MODEL.negocio;

public class Admin {
    int PasswordAdmin; 
    String email;
 
    public Admin(int PasswordAdmin, String email) {
        this.PasswordAdmin = PasswordAdmin;
        this.email = email;
    }
    public Admin(){
        
    }
    public int getPasswordAdmin() {
        return PasswordAdmin;
    }

    public void setPasswordAdmin(int PasswordAdmin) {
        this.PasswordAdmin = PasswordAdmin;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
  
}
