package pkgModel;

public class Contact {

	private int contactId;
	private String contactName;
	private String contactEmailAddress;
	private String contactTelephoneNumber;
	
	public Contact() {}
	
	public Contact(int contactId, String contactName, String contactEmailAddress, String contactTelephoneNumber) {
		this.contactId = contactId;
		this.contactName = contactName;
		this.contactEmailAddress = contactEmailAddress;
		this.contactTelephoneNumber = contactTelephoneNumber;
	}
	
	public Contact(String contactName, String contactEmailAddress, String contactTelephoneNumber) {
		this.contactName = contactName;
		this.contactEmailAddress = contactEmailAddress;
		this.contactTelephoneNumber = contactTelephoneNumber;
	}
	
	public int getContactId() {return contactId;}
	public String getContactName() {return contactName;}
	public String getContactEmailAddress() {return contactEmailAddress;}
	public String getContactTelephoneNumber() {return contactTelephoneNumber;}
	
	public void setContactId(int contactId) {this.contactId = contactId;}
	public void setContactName(String contactName) {this.contactName = contactName;}
	public void setContactEmailAddress(String contactEmailAddress) {this.contactEmailAddress = contactEmailAddress;}
	public void setContactTelephoneNumber(String contactTelephoneNumber) {this.contactTelephoneNumber = contactTelephoneNumber;}
	
	@Override
	public String toString() {
	    return String.format(
	        "Contato [ID: %d, Nome: %s, E-mail: %s, Telefone: %s]",
	        contactId, contactName, contactEmailAddress, contactTelephoneNumber
	    );
	}
}
