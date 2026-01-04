public class Person implements Payable, Comparable<Person> {
    private static int counter=0;
    private int id;
    private String name;
    private String surname;
    public Person() {
        counter++;
        id=counter;
        name="Unkown";
        surname="Unkown";
    }
    public Person(String name, String surname) {
        counter++;
        id=counter;
        this.name=name;
        this.surname=surname;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname){
        this.surname=surname;
    }
    public String getPosition() {
        return "Student";
    }
    @Override
    public String toString() {
        return id+ "  "+name+" "+surname;
    }
    public double getPaymentAmount() {
        return 0.0;
    }
    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }


}
