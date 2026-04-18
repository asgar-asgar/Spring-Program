package SpringBasic._9JavaConfig_List_DynamicDataInsertion;

public class student {
    String name;
    int marks;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }


    void display()
    {
        System.out.println(name);
        System.out.println(marks);
    }
}

