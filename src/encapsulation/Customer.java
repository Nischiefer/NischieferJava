package encapsulation;
//POJO or Model class
public class Customer {
	private int id;
	private String name;
	private String city;
	private int age;				// *right click-> source -> generate getters and setters-> select all and applied*
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override						// *right click-> source -> generate to string*
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", city=" + city + ", age=" + age + "]";
	}
	
	
	
}	
