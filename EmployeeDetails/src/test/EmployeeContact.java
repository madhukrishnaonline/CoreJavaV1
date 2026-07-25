package test;

public class EmployeeContact {
	public String city, addr, cell;

	public EmployeeContact(String city,String addr,String cell) {
          this.city = city;
          this.addr = addr;
          this.cell = cell;
	}

	public String toString() {
		return "City:" + city + "\nAddress: " + addr + "\nCell: " + cell;
	}
}
