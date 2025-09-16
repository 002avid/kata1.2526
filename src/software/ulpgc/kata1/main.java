package software.ulpgc.kata1;

import java.time.LocalDate;

public class main {
    public static void main(String[] args) {
        Person person = new Person("pepe", LocalDate.of(2004, 7, 3));
        System.out.println(person);
    }
}
