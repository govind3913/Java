import java.util.Objects;


class Employee {

    private String empId;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String newJoiner;
    private int salary;
    private int rating;

    public Employee(String empId, String firstName, String lastName, String email, String gender,
                    String newJoiner, int salary, int rating) {
        this.empId = empId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.gender = gender;
        this.newJoiner = newJoiner;
        this.salary = salary;
        this.rating = rating;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getNewJoiner() {
        return newJoiner;
    }

    public void setNewJoiner(String newJoiner) {
        this.newJoiner = newJoiner;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Employee)) {
            return false;
        }
        Employee employee = (Employee) other;
        return salary == employee.salary
                && rating == employee.rating
                && Objects.equals(empId, employee.empId)
                && Objects.equals(firstName, employee.firstName)
                && Objects.equals(lastName, employee.lastName)
                && Objects.equals(email, employee.email)
                && Objects.equals(gender, employee.gender)
                && Objects.equals(newJoiner, employee.newJoiner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empId, firstName, lastName, email, gender, newJoiner, salary, rating);
    }

    @Override
    public String toString() {
        return "Employee(empId=" + empId + ", firstName=" + firstName + ", lastName=" + lastName
                + ", email=" + email + ", gender=" + gender + ", newJoiner=" + newJoiner
                + ", salary=" + salary + ", rating=" + rating + ")";
    }
}
