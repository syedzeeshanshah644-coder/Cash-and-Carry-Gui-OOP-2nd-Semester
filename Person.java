
package Project;

public class Person {

         protected String Email;
       protected String Password;

    public Person() {
        Email = "";
        Password = "";
    }

    public Person(String Email, String Password) {
        this.Email = Email;
        this.Password = Password;
    }

    String getEmail() {
        return this.Email;
    }

    String getPassword() {
        return this.Password;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }
}