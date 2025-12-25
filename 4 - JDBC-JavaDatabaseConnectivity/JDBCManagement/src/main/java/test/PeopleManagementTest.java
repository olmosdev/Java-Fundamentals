package test;

import data.PersonDAO;
import domain.Person;
import java.util.List;

public class PeopleManagementTest {

    public static void main(String[] args) {
        PersonDAO personDao = new PersonDAO();
        int affectedRecords = 0;
        
        // Selecting records
        List<Person> people = personDao.select();
        for (Person person : people) {
            System.out.println("person = " + person);
        }
        System.out.println("");
        
        // Insering a new records
        Person newPerson = new Person("Andrea", "Nordan", "neni@example.com", "3345967854");
        affectedRecords = personDao.insert(newPerson);
        people = personDao.select();
        people.forEach(person -> {
            System.out.println("person = " + person);
        });
        System.out.printf("%d records were added\n\n", affectedRecords);
        
        // Updating a record
        Person modifiedPerson = new Person(4, "Antonia", "Quesada", "xd@example.com", "3311664585");
        affectedRecords = personDao.update(modifiedPerson);
        people = personDao.select();
        people.forEach(person -> {
            System.out.println("person = " + person);
        });
        System.out.printf("%d records were affected\n\n", affectedRecords);
        
        // Deliting a record
        Person deletedPerson = new Person(14, "Andrea", "Nordan", "neni@example.com", "3345967854");
        affectedRecords = personDao.delete(deletedPerson);
        people = personDao.select();
        people.forEach(person -> {
            System.out.println("person = " + person);
        });
        System.out.printf("%d records were deleted\n\n", affectedRecords);
    }
}
