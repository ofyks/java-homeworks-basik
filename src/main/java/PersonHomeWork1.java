public class PersonHomeWork1 {

    String firstName;
    String lastName;
    int age;

    void introduce() {

        System.out.println("Привет, меня зовут " + firstName + " " + lastName + ". Мне " + age + " лет");
    }

    public static void main(String[] args) {
        PersonHomeWork1 person = new PersonHomeWork1();

        person.firstName = "Nikolay";
        person.lastName = "Baskov";
        person.age = 25;

        person.introduce();
    }
}
