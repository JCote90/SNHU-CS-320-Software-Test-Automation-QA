package contactService;

import java.util.HashMap;

public class ContactService {
	
	private HashMap<String, Contact> contacts = new HashMap<>();

	public void addContact(Contact contact) {
		
		if (contact == null) {
			throw new IllegalArgumentException("Contact cannot be null");
		}
		
		if (contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Contact ID already exists");
		}
		
		contacts.put(contact.getContactId(), contact);
	}
	
	public void deleteContact(String contactId) {
		
		if (!contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact ID does not exist");
			
		}
		
		contacts.remove(contactId);
	}
	
	public void updateFirstName(String contactId, String firstName) {
		
		if (!contacts.containsKey(contactId)) {
			
			throw new IllegalArgumentException("Contact ID does not exist");
			
		}
		
		contacts.get(contactId).setFirstName(firstName);
	}
	
	public void updateLastName(String contactId, String lastName) {
		
		if (!contacts.containsKey(contactId)) {
			
			throw new IllegalArgumentException("Contact ID does not exist");
			
		}
		
		contacts.get(contactId).setLastName(lastName);
	}
	
	public void updatePhone(String contactId, String phone) {
		
		if (!contacts.containsKey(contactId)) {
			
			throw new IllegalArgumentException("Contact ID does not exist");
			
		}
		
		contacts.get(contactId).setPhone(phone);
	
	}
	
	public void updateAddress(String contactId, String address) {
		
		if (!contacts.containsKey(contactId)) {
			
			throw new IllegalArgumentException("Contact ID does not exist");
			
		}
		
		contacts.get(contactId).setAddress(address);
	}
	
	public Contact getContact(String contactId) {
	    return contacts.get(contactId);
	}
}
