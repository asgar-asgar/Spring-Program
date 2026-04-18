package SpringBasic._7HandleMultipleConfigFile;

public class employee {
    private String name;
    private int salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return salary;
    }

    public void setMarks(int marks) {
        this.salary = marks;
    }

    public void display()
    {
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }

}
