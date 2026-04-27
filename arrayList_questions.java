import java.util.*;
public class arrayList_questions
{
    public static void main(String[] args)
    {
        // create an arraylist
        List<Integer> student = new ArrayList<>();

        // add 5 marks
        student.add(10);
        student.add(20);
        student.add(30);
        student.add(40);
        student.add(50);
        System.out.println(student);

        // insert mark at specific index
        student.add(2, 60);
        System.out.println(student);

        // update mark at specific index
        student.set(4, 90);
        System.out.println(student);

        // remove element at particular index
        student.remove(3);
        System.out.println(student);

        // remove element by value
        student.remove(student.indexOf(30));

        // size of arraylist
        System.out.println(student.size());
    }
}