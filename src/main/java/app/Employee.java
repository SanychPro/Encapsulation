package app;

public class Employee {
    private final String fullName;
    private final String jobTitle;
    private final String email;
    private final String phone;
    private final int age;


    public Employee(String fullName, int age, String jobTitle, String phone, String email) {
        this.fullName = fullName;
        this.age = age;
        this.jobTitle = jobTitle;
        this.phone = phone;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }
}

