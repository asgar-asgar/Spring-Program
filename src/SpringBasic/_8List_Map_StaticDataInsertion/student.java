package SpringBasic._8List_Map_StaticDataInsertion;

import java.util.List;
import java.util.Map;


public class student {
    String name;
    int marks;
    List<String> sub;
    Map<String, Integer> subMarks;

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

    public List<String> getSub() {
        return sub;
    }

    public void setSub(List<String> sub) {
        this.sub = sub;
    }

        public Map<String, Integer> getSubMarks() {
        return subMarks;
    }

    public void setSubMarks(Map<String, Integer> subMarks) {
        this.subMarks = subMarks;
    }


    void dispaly()
    {
        System.out.println(name);
        System.out.println(marks);
        System.out.println(sub);
        System.out.println(subMarks);
    }
}