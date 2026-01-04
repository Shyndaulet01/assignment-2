import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        // создаём сотрудников
        Employee e1 = new Employee("Alikhan", "Aldongar", "Singer", 27045.78);
        Employee e2 = new Employee("Nursultan", "Nazarbayev", "Guitarist", 50000.00);

        // создаём студентов
        Student s1 = new Student("Shyndaulet", "Nurmaganbet", 3.8); // не получает стипендию
        Student s2 = new Student("Aizhan", "Nurgalieva", 2.5); // получает стипендию

        // создаём список людей
        ArrayList<Person> people = new ArrayList<>();
        people.add(e1);
        people.add(e2);
        people.add(s1);
        people.add(s2);
        Collections.sort(people);

        printData(people);
    }
    public static void printData(Iterable<Person> people){
        for (Person p : people ) {
            System.out.println(p.toString()+" earns "+p.getPaymentAmount()+" tenge ");
        }
    }

}
