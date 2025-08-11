package controller;
import model.Contact;
import view.AddressBookView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class AddressController {
	private List<Contact> contacts = new ArrayList<>();
	private AddressBookView view = new AddressBookView();
	public void addContact(Contact contact) {
	contacts.add(contact);
	view.showMessage("Contact added: " + contact.getName());
	}
	public void deleteContact(String name) {
	contacts.removeIf(c ->
	c.getName().equalsIgnoreCase(name));
	view.showMessage("Deleted contact: " + name);
	}
	public void editContact(String name, String
	newPhone, String newEmail, String newAddress) {
	for (Contact c : contacts) {
	if (c.getName().equalsIgnoreCase(name)) {
	c.setPhoneNumber(newPhone);
	c.setEmail(newEmail);
	c.setAddress(newAddress);
	view.showMessage("Contact updated: " + name);
	return;
	}
	}
	view.showMessage("Contact not found: " + name);
	}
	public void searchContact(String keyword) {
	view.showContacts(contacts.stream()
	.filter(c ->
	c.getName().equalsIgnoreCase(keyword) ||
	c.getPhoneNumber().equalsIgnoreCase(keyword) ||
	c.getEmail().equalsIgnoreCase(keyword))
	.toList());
	}
	public void sortContactsBy(String criteria) {
		switch (criteria.toLowerCase()) {
		case "name" ->
		contacts.sort(Comparator.comparing(Contact::getName));
		case "phone" ->
		contacts.sort(Comparator.comparing(Contact::getPhoneNumber));
		case "email" ->
		contacts.sort(Comparator.comparing(Contact::getEmail));
		}
		view.showContacts(contacts);
		}
		}


