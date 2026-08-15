package app;

public class Employees {
    public Integer id;
    public String name;
    public Integer age;
    public String position;
    public Double salary;

    @Override
    public String toString() {
        return "Employees{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                '}';
    }
}
