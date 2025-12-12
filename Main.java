import java.util.*;

interface Reportable {
    void generateReport();
}

class Student implements Reportable {
    private String id, name;
    private int marks;

    public Student(String id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String getId() { return id; }
    public int getMarks() { return marks; }

    public String getRole() {
        return "undergrad";
    }

    @Override
    public String toString() {
        return id + " " + name + " (" + marks + ") " + getRole();
    }

    @Override
    public void generateReport() {
        System.out.println("---- Student Report ----");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Role: " + getRole());
        System.out.println("------------------------");
    }
}

class Teacher implements Reportable {
    private String id;
    private String name;
    private String Subject;

    Teacher(String id, String name, String Subject) {
        this.id = id;
        this.name = name;
        this.Subject = Subject;
    }

    public String getId() {
        return id;
    }

    public String name() {
        return name;
    }

    public String Subject() {
        return Subject;
    }

    @Override
    public void generateReport() {
        System.out.println("---- Teacher Report ----");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Subject: " + Subject);
        System.out.println("------------------------");
    }
}

class GraduateStudent extends Student {
    private String area;

    public GraduateStudent(String id, String name, int marks, String area) {
        super(id, name, marks);
        this.area = area;
    }

    @Override
    public String getRole() {
        return "Grad(" + area + ")";
    }

    @Override
    public void generateReport() {
        System.out.println("---- Graduate Student Report ----");
        System.out.println("ID: " + getId());
        System.out.println("Marks: " + getMarks());
        System.out.println("Role: " + getRole());
        System.out.println("------------------------");
    }
}

class Repository<T extends Reportable> {
    private Map<String, T> data = new HashMap<>();

    public void save(String id, T obj) {
        data.put(id, obj);
    }

    public T find(String id) {
        return data.get(id);
    }

    public void delete(String id) {
        data.remove(id);
    }

    public void printRepo() {
        System.out.println("\nRepository now has:");
        for (String key : data.keySet()) {
            System.out.println(key + " -> " + data.get(key));
        }
    }

    public void generateAllReports() {
        System.out.println("\n=== All Reports ===");
        for (T obj : data.values()) {
            obj.generateReport();
        }
    }
}

public class Main {
    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();
        list.add(new Student("s1", "Tarak", 90));
        list.add(new Student("s2", "Skand", 100));
        list.add(new Student("s3", "Dev", 40));
        list.add(new GraduateStudent("G1", "Ansh", 80, "CSE"));

        Repository<Student> repo = new Repository<>();
        for (Student s : list) repo.save(s.getId(), s);

        System.out.println("ALL:");
        list.forEach(System.out::println);

        System.out.println("\nLOOKUP s2:");
        Student s = repo.find("s2");
        System.out.println(s != null ? s : "Not Found");

        Iterator<Student> it = list.iterator();
        while (it.hasNext()) {
            Student st = it.next();
            if (st.getMarks() < 90) {
                it.remove();
                repo.delete(st.getId());
            }
        }

        System.out.println("\nAFTER REMOVAL (marks < 90):");
        list.forEach(System.out::println);

        repo.printRepo();
        repo.generateAllReports();
    }
}
