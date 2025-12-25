// The package can be named as "domain" or "entity"
// DTO = Data Transfer Object
package domain;

public class PersonDTO {
    private int personId;
    private String firstName;
    private String lastName;
    private String mail;
    private String telephoneNumber;
    
    // Empty Constructor
    public PersonDTO() {
    }
    
    // To completely delete an user
    public PersonDTO(int personId) {
        this.personId = personId;
    }
    
    // To insert a new user into the databse
    public PersonDTO(String firstName, String lastName, String mail, String telephoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.mail = mail;
        this.telephoneNumber = telephoneNumber;
    }
    
    // To modify an user
    public PersonDTO(int personId, String firstName, String lastName, String mail, String telephoneNumber) {
        this.personId = personId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mail = mail;
        this.telephoneNumber = telephoneNumber;
    }
    
    // To modify each attribute individually
    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }
    
    // To print state of the object
    @Override
    public String toString() {
        return "Person{" + "personId=" + personId + ", firstName=" + firstName + ", lastName=" + lastName + ", mail=" + mail + ", telephoneNumber=" + telephoneNumber + '}';
    }
}
