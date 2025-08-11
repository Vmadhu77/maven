import controller.AddressController;
import model.Contact;

public class App {
    public static void main(String[] args) {
        AddressController controller = new AddressController();

        controller.addContact(new Contact("Alice", "12345", "alice@example.com", "Street 1"));
        controller.addContact(new Contact("Bob", "67890", "bob@example.com", "Street 2"));

        controller.searchContact("Alice");
        controller.sortContactsBy("name");
        controller.editContact("Bob", "11111", "bob@new.com", "Street 99");
        controller.deleteContact("Alice");
    }
}