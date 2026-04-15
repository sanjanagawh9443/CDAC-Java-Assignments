package model;

public abstract class Employee extends Person {
    private String dept;
    private String desg;
    
    public Employee() {
        System.out.println("in Employee default constructor");
    }



    public Employee(int id, String nm, String m, String dept, String desg) {
        super(id, nm, m);
        this.dept = dept;
        this.desg = desg;
    }
    
    public Employee(int id) {
        super(id);
    }


    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getDesg() {
        return desg;
    }

    public void setDesg(String desg) {
        this.desg = desg;
    }

    public abstract double calculateSal();

    @Override
    public String toString() {
        return super.toString() + "Employee [dept=" + dept + ", desg=" + desg + "]";
    }
}
