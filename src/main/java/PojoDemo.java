public class PojoDemo {

    private int employee_id;
    private String employee_name;
    private String employee_department;

    public PojoDemo(int employee_id, String employee_name, String employee_department) {
        this.employee_id = employee_id;
        this.employee_name = employee_name;
        this.employee_department = employee_department;
    }

    public int getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }

    public String getEmployee_name() {
        return employee_name;
    }

    public void setEmployee_name(String employee_name) {
        this.employee_name = employee_name;
    }

    public String getEmployee_department() {
        return employee_department;
    }

    public void setEmployee_department(String employee_department) {
        this.employee_department = employee_department;
    }

    @Override
    public String toString() {
        return "PojoDemo{" +
                "employee_id=" + employee_id +
                ", employee_name='" + employee_name + '\'' +
                ", employee_department='" + employee_department + '\'' +
                '}';
    }
}
