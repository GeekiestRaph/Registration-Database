public class Student {
    private int id;
    private String name;
    private String gender;
    private String address;
    private String contact;

    public Student(String name, String gender, String address, String contact) {
        this.name = name;
        this.gender = gender;
        this.address = address;
        this.contact = contact;
    }

    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getAddress() { return address; }
    public String getContact() { return contact; }
}
