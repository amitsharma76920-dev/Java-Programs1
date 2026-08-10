import java.util.ArrayList;

class Demo154 {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        
        students.add("Amit");
        students.add("Rahul");
        students.add("Rohit");
        students.add("Vikas");

        System.out.println("Students : " + students);

       
        System.out.println("First Student : " + students.get(0));

        students.set(1, "Ankit");

        System.out.println("After Change : " + students);

        students.remove("Rohit");

        System.out.println("After Remove : " + students);

        System.out.println("Total Students : " + students.size());

        if (students.contains("Amit")) {
            System.out.println("Amit Found!");
        }

        System.out.println("\nAll Students:");

        for (String name : students) {
            System.out.println(name);
        }
    }
}