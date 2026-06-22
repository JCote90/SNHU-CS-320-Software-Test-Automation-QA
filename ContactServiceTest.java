package contactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("123", "John", "Smith", "1234567890", "123 Main St");

        service.addContact(contact);

        assertEquals("John", service.getContact("123").getFirstName());
    }
    
    @Test
    void testDuplicateContactId() {
    	
    	ContactService service = new ContactService();
    	
    	Contact contact1 = new Contact(
    			"123",
    			"John",
    			"Smith",
    			"1234567890",
    			"123 Main St");
    	
    	Contact contact2 = new Contact(
    			"123",
    			"Jane",
    			"Doe",
    			"0987654321",
    			"456 Oak St");
    	
    	service.addContact(contact1);
    	
    	assertThrows(IllegalArgumentException.class, () -> {
    		
    		service.addContact(contact2);
    	
    	});
    	
    }
    
    @Test
    void testDeleteContact() {
    	
    	ContactService service = new ContactService();
    	
    	Contact contact = new Contact("456", "Mark", "Norman", "2345678901", "321 Fake St");
    	
    	service.addContact(contact);
    	
    	service.deleteContact("456");
    	
    	assertNull(service.getContact("456"));
    }
    
    @Test
    void testUpdateFirstName() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "111",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        service.addContact(contact);

        service.updateFirstName("111", "Jane");

        assertEquals("Jane", service.getContact("111").getFirstName());
    }

    @Test
    void testUpdateLastName() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "222",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        service.addContact(contact);

        service.updateLastName("222", "Doe");

        assertEquals("Doe", service.getContact("222").getLastName());
    }

    @Test
    void testUpdatePhone() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "333",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        service.addContact(contact);

        service.updatePhone("333", "0987654321");

        assertEquals("0987654321", service.getContact("333").getPhone());
    }

    @Test
    void testUpdateAddress() {

        ContactService service = new ContactService();

        Contact contact = new Contact(
                "444",
                "John",
                "Smith",
                "1234567890",
                "123 Main St");

        service.addContact(contact);

        service.updateAddress("444", "456 Oak St");

        assertEquals("456 Oak St", service.getContact("444").getAddress());
    }
}