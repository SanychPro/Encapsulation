package app;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();

        Employee employee = new Employee("Yarik", 29, "mechanic", "+380996663399", "yarik.bachok@gmail.com");
        System.out.println(employee.getFullName() + "\n" + employee.getAge() + "\n" + employee.getJobTitle()
                + "\n" + employee.getPhone() + "\n" + employee.getEmail());
    }

}
