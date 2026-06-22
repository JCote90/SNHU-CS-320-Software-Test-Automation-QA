package contactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

	@Test
	void testValidContact() {
		Contact contact = new Contact("1234567890", "John", "Smith", "1234567890", "123 Main St");
		
		assertEquals("1234567890", contact.getContactId());
	}
	
	@Test
	void testInvalidContactIdTooLong() {
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "John", "Smith", "1234567890", "123 Main St");
		});
	}
}
