package kz.kaznu.abay;

public class MainApplication {
    public static void main(String[] args){
        User Andrew = new User("Muratich", "Andrew", "Evegeniev", 2001, "Andrw@gmail.com");
        Andrew.show();

        User[] users = new User[10];

        users[0] = new User("Кожахмет", "Абай", "Бауыржанович", 1970, "123@mail.ru");
        users[1] = new User("Елеусинов", "Мурат", "Даниялович", 1990, "234@mail.ru");
        users[2] = new User("Кадырбекова", "Мира", "Нурланова", 1985, "345@mail.ru");
        users[3] = new User("Мойдодыров", "Алексей", "Кузьменько", 1960, "567@mail.ru");
        users[4] = new User("Смирнова", "Ольга", "Николаевна", 1995, "678@mail.ru");
        users[5] = new User("Федоров", "Дмитрий", "Александрович", 1975, "939@mail.ru");
        users[6] = new User("Башикова", "Ясмин", "Пользователь забыл ввести фамилию", 1980, "n0101@mail.ru");
        users[7] = new User("Васильев", "Сергей", "Михайлович", 1965, "abjkkk@mail.ru");
        users[8] = new User("Андреева", "Анна", "Павловна", 2000, "aoaoamm.ru");
        users[9] = new User("Григорьев", "Михаил", "Олегович", 1978, "???123454@mail.ru");

        for (int i = 0; i < users.length; i++){
            users[i].calculate();
        }

        Box box1 = new Box(5, 6,7, "красный");
        box1.openBox("открыть");
        box1.put("Фонарик");
        box1.paint("Фиолетовый");
        box1.info();

        box1.out();
        box1.closeBox("закрыть");
        
        box1.info();
    }
}
