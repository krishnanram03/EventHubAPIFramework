package api.Payloads;

public class BookingsPojo {
	int eventId;
	String customerName;
	String customerEmail;
	double customerPhone;
	int quantity;

	public int getEventId() {
		return eventId;
	}
	public void setEventId(int eventId) {
		this.eventId = eventId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerEmail() {
		return customerEmail;
	}
	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}
	public double getCustomerPhone() {
		return customerPhone;
	}
	public void setCustomerPhone(double customerPhone) {
		this.customerPhone = customerPhone;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
