package kz.kaznu.abay;

public class User {
    //вводим нужные поля
    private String surname;
    private String name;
    private String secondName;
    private int yearOfBirth;
    private String email;

    // Создаем сеттеры
    public void setSurname(String surname){
        this.surname = surname;
    }

    public void setName(String name){
        this.surname = name;
    }

    public void setSecondName(String secondName){
        this.secondName = secondName;
    }

    public void setYearOfBirth(int yearOfBirth){
        this.yearOfBirth = yearOfBirth;
    }

    public void setEmail(String email){
        this.email = email;
    }

    //создаем конструктор по вводу данных
    public User(String surname, String name, String secondName, int yearOfBirth, String email){
        this.surname = surname;
        this.name = name;
        this.secondName = secondName;
        this.yearOfBirth = yearOfBirth;
        this.email = email;
    }

    //метод по вычислению возраста
    public void calculate(){
        double year2025 = 2025;
        if (year2025 - yearOfBirth > 40){
            System.out.println(surname + " " + name  + " " + secondName  + " " + yearOfBirth  + " " + email);
        } else {
            System.out.println("Пользователь меньше 40 лет. Доступ отсутствует");
        }
    }

    //метод по выводу данных
    public void show(){
        System.out.println( "введенные данные  = " + "ФИО : " + surname + " " + name  + " " + secondName  + " " + "Дата рождения : " + yearOfBirth  + " " + "e-mail : " + email);
    }
}

